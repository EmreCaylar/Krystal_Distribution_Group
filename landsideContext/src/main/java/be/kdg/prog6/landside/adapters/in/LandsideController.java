package be.kdg.prog6.landside.adapters.in;


import be.kdg.prog6.landside.adapters.out.persistance.AppointmentDTO;
import be.kdg.prog6.landside.ports.in.GateUseCase;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.in.MaterialUseCase;
import be.kdg.prog6.landside.ports.in.WeighingBridgeUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/landside")
public class LandsideController {
private final MakeAppointmentUseCase makeAppointmentUseCase;
private final GateUseCase gateUseCase;
private final MaterialUseCase materialUseCase;
private final WeighingBridgeUseCase weighingBridgeUseCase;


    public LandsideController(MakeAppointmentUseCase makeAppointmentUseCase, GateUseCase gateUseCase, MaterialUseCase materialUseCase, WeighingBridgeUseCase weighingBridgeUseCase) {
        this.makeAppointmentUseCase = makeAppointmentUseCase;
        this.gateUseCase = gateUseCase;
        this.materialUseCase = materialUseCase;
        this.weighingBridgeUseCase = weighingBridgeUseCase;
    }

    @GetMapping("/hello")
    public void sayHelloA(){
        System.out.println("Hello BoundedContext A");
    }

    @PostMapping("/appointment")
    public ResponseEntity<String> createAppointmentDTO(@RequestBody AppointmentDTO appointmentDTO) {
        return makeAppointmentUseCase.createAppointment(appointmentDTO);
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
    public ResponseEntity<String> truckWeighIn(@PathVariable String licensePlate, @RequestParam float weight){
        if (weighingBridgeUseCase.weightIn(licensePlate, weight)) {
            return ResponseEntity.ok().body("yeee");
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong");
        }
    }

    @PostMapping("/material/{material}")
    public void getMaterial(@PathVariable String material){

        System.out.println(materialUseCase.getMaterial(material));
    }
}
