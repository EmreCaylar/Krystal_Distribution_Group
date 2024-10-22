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

    @PostMapping("/appointmentBetter")
    public ResponseEntity<String> createAppointmentDTOBetter(@RequestBody AppointmentDTO appointmentDTO) {
        return makeAppointmentUseCase.createAppointmentBetter(appointmentDTO);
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
