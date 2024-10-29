package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.adapters.out.messaging.commands.WarehouseCommand;
import be.kdg.prog6.landside.adapters.out.messaging.eventEntity.WeighInEvent;
import be.kdg.prog6.landside.adapters.out.persistance.AppointmentDTO;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.in.MaterialUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import be.kdg.prog6.landside.ports.out.MaterialPort;
import be.kdg.prog6.landside.ports.out.PublishingEvent;
import be.kdg.prog6.landside.ports.out.SaveLoadedTruck;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.UUID;


@Service
public class MakeAppointmentImpl implements MakeAppointmentUseCase, MaterialUseCase {


    private static final Logger log = LoggerFactory.getLogger(MakeAppointmentImpl.class);
    private final AppointmentPort saveMadeAppointment;
    private final MaterialPort materialPort;
    private final RestTemplate restTemplate;
    private final SaveLoadedTruck saveLoadedTruck;
    private final PublishingEvent publishingEvent;

    public MakeAppointmentImpl(AppointmentPort saveMadeAppointment, MaterialPort materialPort, RestTemplate restTemplate, SaveLoadedTruck saveLoadedTruck, PublishingEvent publishingEvent) {
        this.saveMadeAppointment = saveMadeAppointment;
        this.materialPort = materialPort;
        this.restTemplate = restTemplate;
        this.saveLoadedTruck = saveLoadedTruck;
        this.publishingEvent = publishingEvent;
    }

//    @Override
//    public ResponseEntity<String> createAppointment(AppointmentDTO appointmentDTO) {
//        Truck truck = new Truck(appointmentDTO.licensePlate(), appointmentDTO.truckWeightGross(), appointmentDTO.truckWeightNet());
//        saveLoadedTruck.SaveTruck(truck);
//        LocalDateTime roundedTime = roundToNearestHour(appointmentDTO.appointmentDateTime());
//
//        String apiUrl = "http://localhost:8090/api/warehousing/check-capacity?sellerId=" + appointmentDTO.sellerId() + "&material=" + appointmentDTO.material();
//        Map<UUID, Boolean> response = restTemplate.getForObject(apiUrl, Map.class);
//
//        String uuid = "";
//        Boolean roomForMore = null;
//        if (!response.isEmpty()) {
//            // Use iterator to get the first entry
//            Map.Entry<UUID, Boolean> firstEntry = response.entrySet().iterator().next();
//
//            // Print the first key-value pair
//            uuid = String.valueOf(firstEntry.getKey());
//            roomForMore = firstEntry.getValue();
//
//        }
//        WeighInEvent deliverEvent = new WeighInEvent(appointmentDTO.licensePlate(), appointmentDTO.sellerId(), appointmentDTO.material());
//        publishingEvent.publish(deliverEvent);
//
//        if (Boolean.FALSE.equals(roomForMore)) {
//            return ResponseEntity.badRequest().body("Not enough space in the warehouse for this delivery.");
//        }
//
//        // Check if the maximum number of appointments has been reached
//        if (amountOfAppointments(roundedTime)){
//            DeliveryAppointment appointment = new DeliveryAppointment( truck, appointmentDTO.appointmentDateTime(), appointmentDTO.amount(), appointmentDTO.material(), UUID.fromString(uuid));
//            saveMadeAppointment.SaveAppointment(appointment);
//            return ResponseEntity.status(HttpStatus.CREATED)
//                    .body("The appointment has been made");
//        } else {
//            return ResponseEntity.status(HttpStatus.FORBIDDEN)
//                    .body("The maximum amount of appointments has been reached for this date.");
//        }
//    }

    @Override
    public ResponseEntity<String> createAppointment(AppointmentDTO appointmentDTO) {
        Truck truck = new Truck(appointmentDTO.licensePlate(), appointmentDTO.truckWeightGross(), appointmentDTO.truckWeightNet());
        LocalDateTime roundedTime = roundToNearestHour(appointmentDTO.appointmentDateTime());

        WeighInEvent deliverEvent = new WeighInEvent(appointmentDTO.licensePlate(), appointmentDTO.sellerId(), appointmentDTO.material());
        WarehouseCommand warehouse = publishingEvent.publishWeighIn(deliverEvent);


        if (Boolean.FALSE.equals(warehouse.isHasSpace())) {
            return ResponseEntity.badRequest().body("Not enough space in the warehouse for this delivery.");
        }

        // Check if the maximum number of appointments has been reached
        if (amountOfAppointments(roundedTime)){
            DeliveryAppointment appointment = new DeliveryAppointment( truck, appointmentDTO.appointmentDateTime(), appointmentDTO.amount(), appointmentDTO.material(), UUID.fromString(warehouse.getWarehouseId()));
            saveLoadedTruck.SaveTruck(truck);
            saveMadeAppointment.SaveAppointment(appointment);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("The appointment has been made");
        } else {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("The maximum amount of appointments has been reached for this date.");
        }
    }

















    @Override
    public boolean amountOfAppointments(LocalDateTime dateTime) {
        return saveMadeAppointment.getAppointmentsAtHour(dateTime).size() < 40;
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
}
