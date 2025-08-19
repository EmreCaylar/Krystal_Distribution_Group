package be.kdg.prog6.landside.adapters.in;


import be.kdg.prog6.landside.adapters.out.persistance.AppointmentDTO;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;
import be.kdg.prog6.landside.ports.in.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@RestController
@RequestMapping("/landside")
public class LandsideController {
    private final MakeAppointmentUseCase makeAppointmentUseCase;
    private final GateUseCase gateUseCase;
    private final WeighingBridgeUseCase weighingBridgeUseCase;
    private final ConveyorUseCase conveyorUseCase;
private final GetAppointmentsUseCase getAppointmentsUseCase;
    private static final Logger log = LoggerFactory.getLogger(LandsideController.class);



    public LandsideController(MakeAppointmentUseCase makeAppointmentUseCase, GateUseCase gateUseCase, WeighingBridgeUseCase weighingBridgeUseCase, ConveyorUseCase conveyorUseCase, GetAppointmentsUseCase getAppointmentsUseCase) {
        this.makeAppointmentUseCase = makeAppointmentUseCase;
        this.gateUseCase = gateUseCase;
        this.weighingBridgeUseCase = weighingBridgeUseCase;
        this.conveyorUseCase = conveyorUseCase;
        this.getAppointmentsUseCase = getAppointmentsUseCase;
    }

    @GetMapping("/hello")
    @PreAuthorize("hasAuthority('user')")
    public void sayHelloA(){
        System.out.println("Hello BoundedContext A");
    }

    @PostMapping("/appointment")
    public ResponseEntity<String> createAppointmentDTO(@RequestBody AppointmentDTO appointmentDTO) {
        try {
            UUID.fromString(appointmentDTO.sellerId());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid appointment ID format.");
        }

        DeliveryAppointment appointment = makeAppointmentUseCase.createAppointment(appointmentDTO);
        if (appointment != null) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Appointment request was saved successfully, check back later for confirmation. If you want to check the status of your appointment, please use the GET method on /landside/appointment/" + appointment.getAppointmentId() + " with your truck's license plate.");
        } else {
            return ResponseEntity.badRequest()
                    .body("Not enough space in the warehouse for this delivery.");
        }
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<DeliveryAppointment>> getAppointmentsByDate(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        List<DeliveryAppointment> appointments = getAppointmentsUseCase.fetchAppointmentsOnDate(date);
        if (appointments.isEmpty()) {
            log.warn("No appointments");
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(appointments);
    }

    @GetMapping("/trucks-on-site")
    public ResponseEntity<Integer> getTrucksOnSite(
            @RequestParam(value = "date", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        if (date == null) {
            date = LocalDate.now();
        }

        int count = getAppointmentsUseCase.fetchCountOfPresentTrucks(date);
        return ResponseEntity.ok(count);
    }


    @GetMapping("/appointment/{uuid}")
    public ResponseEntity<String> getAppointmentStatus(@PathVariable String uuid){
        UUID appointmentUUID;
        try {
            appointmentUUID = UUID.fromString(uuid); // Validate UUID format
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid shipping order ID format.");
        }
        boolean isConfirmed = makeAppointmentUseCase.checkAppointmentStatus(appointmentUUID);
        if (isConfirmed) {
            return ResponseEntity.status(HttpStatus.OK).body("Appointment found and confirmed");
        } else {
            return ResponseEntity.status(HttpStatus.OK).body("Appointment fetched successfully, but was not confirmed yet, check back later.");
        }
    }

    @PostMapping("/gate/truck/{licensePlate}/time/{time}")
    public ResponseEntity<String> truckArrivalAtGate(@PathVariable String licensePlate, @PathVariable LocalDateTime time){
        try {
            if (gateUseCase.truckArrival(licensePlate, time) != null){
                return ResponseEntity.status(HttpStatus.FOUND)
                        .body("Appointment has been found, continue to weighing bridge");
            }else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No appointment for this truck, check the time, you might be too early or too late");
            }

        } catch (Exception e){
            throw new NoSuchElementException("Error: ", e);
        }
    }

    @PostMapping("/weighingBridge/in/licensePlate/{licensePlate}")
    public ResponseEntity<String> truckWeighIn(@PathVariable String licensePlate, @RequestParam String weight){
        if (weighingBridgeUseCase.weightIn(licensePlate, Float.parseFloat(weight))) {
            return ResponseEntity.ok().body("You may continue to warehouse: " + weighingBridgeUseCase.getWarehouse(licensePlate));
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong");
        }
    }

    @PostMapping("/conveyorBelt/licensePlate/{licensePlate}")
    public ResponseEntity<String> dropOffGoods(@PathVariable String licensePlate){
        PayloadDeliveryTicket pdt = conveyorUseCase.dropOffGoods(licensePlate);
        if (pdt != null) {
            return ResponseEntity.ok().body("dropped off successfully, here is your delivery ticket: " + pdt + ". You may now leave the port. Thank you for your service!");
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong");
        }
    }

    @PostMapping("/weighingBridge/out/licensePlate/{licensePlate}/pdt/{pdt}")
    public ResponseEntity<String> truckWeighOut(@PathVariable String licensePlate, @PathVariable UUID pdt, @RequestParam float weight){
        if (weighingBridgeUseCase.weighOut(pdt, licensePlate, weight)) {
            return ResponseEntity.ok().body("Thank you for delivering your goods, you may leave now");
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong");
        }
    }
}
