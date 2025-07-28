package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.WeighingBridgeUseCase;
import be.kdg.prog6.landside.ports.out.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class WeighingBridgeImpl implements WeighingBridgeUseCase {
    private static final Logger log = LoggerFactory.getLogger(WeighingBridgeImpl.class);
    private AppointmentPort appointmentPort;
    private TruckPort truckPort;
    private UpdateAppointmentPort updateAppointmentPort;
    private LoadPDTPort loadPDTPort;
    private UpdatePDTPort updatePDTPort;

    public WeighingBridgeImpl(AppointmentPort appointmentPort, TruckPort truckPort, UpdateAppointmentPort updateAppointmentPort, LoadPDTPort loadPDTPort, UpdatePDTPort updatePDTPort) {
        this.appointmentPort = appointmentPort;
        this.truckPort = truckPort;
        this.updateAppointmentPort = updateAppointmentPort;
        this.loadPDTPort = loadPDTPort;
        this.updatePDTPort = updatePDTPort;
    }

    @Override
    public boolean weightIn(String licensePlate, float weight) {
        log.error("checking........ ");
//        TODO: Swith to using uuid from license plate
        Truck truck = truckPort.getTruck(licensePlate);
        DeliveryAppointment appointment = appointmentPort.getAppointment(truck);
        appointment.setWeight(weight);
        updateAppointmentPort.updateAppointment(appointment);
        if (appointment.weightChecksOnIn()){
            log.debug("check success");
            return true;
        }else {
            log.error("Weight on arrival and appointment weight do not match. Please check the truck's weight or appointment details.");
            return false;
        }
    }

    @Override
    public boolean weighOut(UUID pdt, String licensePlate, float weight) {
        PayloadDeliveryTicket payloadDeliveryTicket = loadPDTPort.loadPDT(pdt);
        payloadDeliveryTicket.setAmount(weight);
        updatePDTPort.updatePDT(payloadDeliveryTicket);
        Truck truck = truckPort.getTruck(licensePlate);
        DeliveryAppointment appointment = appointmentPort.getAppointment(truck);
        appointment.setTruckWeightOnDeparture(weight);
        appointment.setCompleted(true);
        appointment.setOnSite(false);
        appointment.setDepartureTime(LocalDateTime.now());
        appointment.setNetWeightDelivered(appointment.getTruckWeightOnArrival() - weight);
        updateAppointmentPort.updateAppointment(appointment);
        return appointment.weightChecksOnOut();
    }

    @Override
    public UUID getWarehouse(String licensePlate) {
        return appointmentPort.getAppointment(truckPort.getTruck(licensePlate)).getDesignatedWarehouse();
    }
}
