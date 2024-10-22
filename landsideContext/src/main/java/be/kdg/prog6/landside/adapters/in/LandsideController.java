package be.kdg.prog6.landside.adapters.in;


import be.kdg.prog6.landside.adapters.out.persistance.AppointmentDTO;
import be.kdg.prog6.landside.ports.in.GateUseCase;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.in.MaterialUseCase;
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
    private final RestTemplate restTemplate;
    private Logger logger = LoggerFactory.getLogger(this.getClass());


    public LandsideController(MakeAppointmentUseCase makeAppointmentUseCase, GateUseCase gateUseCase, MaterialUseCase materialUseCase, RestTemplate restTemplate) {
        this.makeAppointmentUseCase = makeAppointmentUseCase;
        this.gateUseCase = gateUseCase;
        this.materialUseCase = materialUseCase;
        this.restTemplate = restTemplate;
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

//        if (gateUseCase.isAllowedToEnter(licensePlate, time)){
//
//        }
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

    @PostMapping("/material/{material}")
    public void getMaterial(@PathVariable String material){

        System.out.println(materialUseCase.getMaterial(material));
    }
}
