package be.kdg.prog6.landside.adapters.in;


import be.kdg.prog6.common.persistance.WarehouseCapacityCheckRequest;
import be.kdg.prog6.landside.adapters.out.persistance.AppointmentDTO;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.GateUseCase;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.in.MakeTruckUseCase;
import be.kdg.prog6.landside.ports.in.MaterialUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/landside")
public class LandsideController {
private final MakeAppointmentUseCase makeAppointmentUseCase;
private final MakeTruckUseCase makeTruckUseCase;
private final GateUseCase gateUseCase;
private final MaterialUseCase materialUseCase;
    private final RestTemplate restTemplate;
    private Logger logger = LoggerFactory.getLogger(this.getClass());


    public LandsideController(MakeAppointmentUseCase makeAppointmentUseCase, MakeTruckUseCase makeTruckUseCase, GateUseCase gateUseCase, MaterialUseCase materialUseCase, RestTemplate restTemplate) {
        this.makeAppointmentUseCase = makeAppointmentUseCase;
        this.makeTruckUseCase = makeTruckUseCase;
        this.gateUseCase = gateUseCase;
        this.materialUseCase = materialUseCase;
        this.restTemplate = restTemplate;
    }

    @GetMapping("/hello")
    public void sayHelloA(){
        System.out.println("Hello BoundedContext A");
    }

    @PostMapping("/appointment")
    public ResponseEntity<String> createAppointmentDTO(
            @RequestBody AppointmentDTO appointmentDTO) {
        LocalDateTime roundedTime = roundToNearestHour(appointmentDTO.appointmentDateTime());
        Truck truck = makeTruckUseCase.createTruck(appointmentDTO.licensePlate());

        logger.debug("Sending to warehouse: sellerID {}, material {}", appointmentDTO.sellerId(), appointmentDTO.material());

        // TODO: use projecting instead of api call
        String apiUrl = "http://localhost:8090/api/warehousing/check-capacity?sellerId=" + appointmentDTO.sellerId() + "&material=" + appointmentDTO.material();
        Map<UUID, Boolean> response = restTemplate.getForObject(apiUrl, Map.class);


        String uuid = "";
        Boolean roomForMore = null;
        if (!response.isEmpty()) {
            // Use iterator to get the first entry
            Map.Entry<UUID, Boolean> firstEntry = response.entrySet().iterator().next();

            // Print the first key-value pair
            uuid = String.valueOf(firstEntry.getKey());
            roomForMore = firstEntry.getValue();
        }
        logger.debug("space {}", roomForMore);
        // Check if the response indicates enough space
        if (!roomForMore) {
            logger.debug("Not enough space in the warehouse for material: {}", appointmentDTO.material());
            return ResponseEntity.badRequest().body("Not enough space in the warehouse for this delivery.");
        }

        // Check if the maximum number of appointments has been reached
        if (makeAppointmentUseCase.amountOfAppointments(roundedTime)) {
            logger.error("uuid: {}", uuid);
            makeAppointmentUseCase.createAppointment(roundedTime, truck, appointmentDTO.amount(), appointmentDTO.material(), UUID.fromString(uuid));
            return ResponseEntity.ok("Appointment created successfully.");
        } else {
            logger.debug("The maximum amount of appointments has been reached for {}", roundedTime);
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("The maximum amount of appointments has been reached for this date.");
        }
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

    @PostMapping("/gate/truck/{licensePlate}/time/{time}")
    public void truckArrivalAtGate(@PathVariable String licensePlate, @PathVariable LocalDateTime time){
        if (gateUseCase.isAllowedToEnter(licensePlate, time)){

        }
    }

    @PostMapping("/material/{material}")
    public void getMaterial(@PathVariable String material){

        System.out.println(materialUseCase.getMaterial(material));
    }
}
