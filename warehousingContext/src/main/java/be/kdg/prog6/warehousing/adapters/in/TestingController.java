package be.kdg.prog6.warehousing.adapters.in;

import be.kdg.prog6.warehousing.adapters.in.messaging.commands.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import be.kdg.prog6.warehousing.ports.out.RegisterShipment;
import be.kdg.prog6.warehousing.ports.out.WarehouseLoadPort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/admin")
public class TestingController {
private final RegisterShipment registerShipment;
private final WarehouseLoadPort warehouseLoadPort;
private final ReceiveShipmentUseCase receiveShipmentUseCase;


    public TestingController(RegisterShipment registerShipment, WarehouseLoadPort warehouseLoadPort, ReceiveShipmentUseCase receiveShipmentUseCase) {
        this.registerShipment = registerShipment;
        this.warehouseLoadPort = warehouseLoadPort;
        this.receiveShipmentUseCase = receiveShipmentUseCase;
    }



    @GetMapping("/receiveShipment/{stock}")
    public void getShipment(@PathVariable int stock){
        receiveShipmentUseCase.receiveShipment(new IncomingShipmentCommand(stock, new Warehouse.WarehouseUUID(UUID.fromString("2f5a8d2b-3f26-46a4-9a1d-2e8c5d3b421b")), null));
        System.out.println("Hello BoundedContext B");
    }

    @GetMapping("/getStock")
    public void checkStock(){
        warehouseLoadPort.LoadWarehouseOfId(new Warehouse.WarehouseUUID(UUID.fromString("2f5a8d2b-3f26-46a4-9a1d-2e8c5d3b421b")))
                .ifPresentOrElse(
                        warehouse -> System.out.println("Warehouse found: " + warehouse + warehouse.getCurrentStock()),
                        () -> System.out.println("Warehouse not found")
                );
        System.out.println("Hello BoundedContext B");
    }


}