package be.kdg.prog6.landside.adapters.in;


import be.kdg.prog6.landside.adapters.out.db.TruckRepository;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.GateUseCase;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.in.MakeTruckUseCase;
import be.kdg.prog6.landside.ports.in.MaterialUseCase;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class LandsideController {
private final MakeAppointmentUseCase makeAppointmentUseCase;
private final MakeTruckUseCase makeTruckUseCase;
private final GateUseCase gateUseCase;
private final MaterialUseCase materialUseCase;
    private Logger logger = LoggerFactory.getLogger(this.getClass());


    public LandsideController(MakeAppointmentUseCase makeAppointmentUseCase, MakeTruckUseCase makeTruckUseCase, GateUseCase gateUseCase, MaterialUseCase materialUseCase) {
        this.makeAppointmentUseCase = makeAppointmentUseCase;
        this.makeTruckUseCase = makeTruckUseCase;
        this.gateUseCase = gateUseCase;
        this.materialUseCase = materialUseCase;
    }

    @GetMapping("/hello")
    public void sayHelloA(){
        System.out.println("Hello BoundedContext A");
    }

    @PostMapping("/appointment/date/{date}/license/{licensePlate}/type/{material}/amount/{amount}")
    public void createAppointment(@PathVariable LocalDateTime date, @PathVariable String licensePlate, @PathVariable String material, @PathVariable int amount){
        LocalDateTime roundedTime = roundToNearestHour(date);
        Truck truck = makeTruckUseCase.createTruck(licensePlate);
        if(makeAppointmentUseCase.amountOfAppointments(roundedTime)){
            makeAppointmentUseCase.createAppointment(roundedTime, truck, amount, material);
        } else {
            logger.error("The maximum amount of appointments has been reached for {}", roundedTime);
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
//    @PostMapping("/truck/{licensePlate}/client/{clientId}")
//    public void createTruck(PathVariable String licensePlate, PathVariable UUID clientId){
//        TODO: make it possible to add a truck first
//    }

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
