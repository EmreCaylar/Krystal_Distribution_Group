package be.kdg.prog6.warehousing.adapters.in;

import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.ports.in.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WarehousingController {
    private ReceiveShipmentUseCase receiveShipmentUseCase;

    public WarehousingController(ReceiveShipmentUseCase receiveShipmentUseCase) {
        this.receiveShipmentUseCase = receiveShipmentUseCase;
    }

    private static final Logger log = LoggerFactory.getLogger(WarehousingController.class);

    @GetMapping("/hellob")
    public void sayHelloB(){
        System.out.println("Hello BoundedContext B");
    }

    @PostMapping("/receiveShipment/amount/{amount}")
    public void receiveShipment(@PathVariable int amount){
        receiveShipmentUseCase.receiveShipment(new IncomingShipmentCommand(amount, new Warehouse() ));

    }
}
