package be.kdg.prog6.landside.adapters.in;


import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
public class ARestController {
private final MakeAppointmentUseCase makeAppointmentUseCase;

    public ARestController(MakeAppointmentUseCase makeAppointmentUseCase) {
        this.makeAppointmentUseCase = makeAppointmentUseCase;
    }

    @GetMapping("/hello")
    public void sayHelloA(){
        System.out.println("Hello BoundedContext A");
    }

    @PostMapping("/appointment/date/{date}")
    public void createAppointment(@PathVariable LocalDateTime date){
        System.out.println(makeAppointmentUseCase.createAppointment(date));
        System.out.println("appointment made");
    }

//    @PostMapping("/truck/{licensePlate}/client/{clientId}")
//    public void createTruck(PathVariable String licensePlate, PathVariable UUID clientId){
//        TODO: make it possible to add a truck first
//    }
}
