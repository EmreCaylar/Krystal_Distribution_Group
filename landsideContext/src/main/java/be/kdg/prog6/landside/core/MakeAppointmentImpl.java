package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.events.WarehouseStorageEvent;
import be.kdg.prog6.landside.adapters.out.persistance.AppointmentDTO;
import be.kdg.prog6.landside.domain.AppointmentStatus;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.events.eventEntity.AppointmentInformationCommand;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.in.MaterialUseCase;
import be.kdg.prog6.landside.ports.in.ProcessAppointmentUseCase;
import be.kdg.prog6.landside.ports.out.*;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.UUID;


@Service
public class MakeAppointmentImpl implements MakeAppointmentUseCase, MaterialUseCase, ProcessAppointmentUseCase {


    private static final Logger log = LoggerFactory.getLogger(MakeAppointmentImpl.class);
    private final AppointmentPort appointmentPort;
    private final MaterialPort materialPort;
    private final RestTemplate restTemplate;
    private final SaveLoadedTruck saveLoadedTruck;
    private final PublishingEvent publishingEvent;
    private final UpdateAppointmentPort updateAppointmentPort;
    private final AppointmentLoadAtHourPort appointmentLoadAtHourPort;
    private final RemoveTruckPort removeTruckPort;

    public MakeAppointmentImpl(AppointmentPort saveMadeAppointment, MaterialPort materialPort, RestTemplate restTemplate, SaveLoadedTruck saveLoadedTruck, PublishingEvent publishingEvent, UpdateAppointmentPort updateAppointmentPort, AppointmentLoadAtHourPort appointmentLoadAtHourPort, RemoveTruckPort removeTruckPort) {
        this.appointmentPort = saveMadeAppointment;
        this.materialPort = materialPort;
        this.restTemplate = restTemplate;
        this.saveLoadedTruck = saveLoadedTruck;
        this.publishingEvent = publishingEvent;
        this.updateAppointmentPort = updateAppointmentPort;
        this.appointmentLoadAtHourPort = appointmentLoadAtHourPort;
        this.removeTruckPort = removeTruckPort;
    }

    @Override
    public DeliveryAppointment createAppointment(AppointmentDTO appointmentDTO) {
        Truck truck = new Truck(appointmentDTO.licensePlate(), appointmentDTO.truckWeightGross(), appointmentDTO.truckWeightNet(), false);
        saveLoadedTruck.saveTruck(truck);
        DeliveryAppointment appointment = new DeliveryAppointment(truck, appointmentDTO.appointmentDateTime(), appointmentDTO.amount(), appointmentDTO.material(), AppointmentStatus.PENDING);
        updateAppointmentPort.updateAppointment(appointment);

        AppointmentInformationCommand deliverEvent = new AppointmentInformationCommand(appointment.getAppointmentId() ,appointmentDTO.licensePlate(), appointmentDTO.sellerId(), appointmentDTO.material());
        try {
            publishingEvent.warehouseStorageQuery(deliverEvent);

        }catch (Exception e) {
            log.error("Error publishing weigh-in event: {}", e.getMessage());
            return null;
        }
        return appointment;
    }

    @Override
    public boolean amountOfAppointments(LocalDateTime dateTime) {
        return appointmentLoadAtHourPort.getAppointmentsAtHour(dateTime).size() < 40;
    }

    @Override
    public boolean checkAppointmentStatus(UUID appointmentId) {
        DeliveryAppointment appointment = appointmentPort.getAppointmentById(appointmentId);
        return appointment.isConfirmed();
    }

    @Override
    public String getMaterial(String name) {
        return materialPort.getMaterialByName(name).getName();
    }

    private static LocalDateTime roundToNearestHour(LocalDateTime dateTime) {
        int minutes = dateTime.getMinute();
        if (minutes >= 30) {
            // Round up to the next hour
            return dateTime.plusHours(1).withMinute(0).withSecond(0).withNano(0);
        } else {
            // Round down to the current hour
            return dateTime.withMinute(0).withSecond(0).withNano(0);
        }
    }

    @Override
    @Transactional
    public void processWarehouseEvent(WarehouseStorageEvent command) {
        DeliveryAppointment appointment = appointmentPort.getAppointmentById(command.getAppointmentId());
        if (!command.isHasSpace()){
            appointment.setRejected();
            updateAppointmentPort.updateAppointment(appointment);
        }
        log.debug("Appointment has space, proceeding with confirmation.");
        LocalDateTime roundedTime = roundToNearestHour(appointment.getAppointmentTime());

        // Check if the maximum number of appointments has been reached
        if (amountOfAppointments(roundedTime)){
            appointment.setConfirmed();
            appointment.setDesignatedWarehouse(command.getWarehouseId());
            updateAppointmentPort.updateAppointment(appointment);
        } else {
            log.debug("Maximum number of appointments reached for time: {}", roundedTime);
        }
    }
}
