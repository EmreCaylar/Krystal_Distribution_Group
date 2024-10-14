package be.kdg.prog6.warehousing.adapters.in;

import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.ports.in.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import be.kdg.prog6.warehousing.ports.in.WarehouseCurrentCapacityUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/warehousing")
public class WarehousingController {
    private Warehouse warehouse;
    private ReceiveShipmentUseCase receiveShipmentUseCase;
    private WarehouseCurrentCapacityUseCase warehouseCurrentCapacityUseCase;

    public WarehousingController(ReceiveShipmentUseCase receiveShipmentUseCase, WarehouseCurrentCapacityUseCase warehouseCurrentCapacityUseCase) {
        this.receiveShipmentUseCase = receiveShipmentUseCase;
        this.warehouseCurrentCapacityUseCase = warehouseCurrentCapacityUseCase;
    }

    private static final Logger log = LoggerFactory.getLogger(WarehousingController.class);

    @GetMapping("/hellob")
    public void sayHelloB(){
        System.out.println("Hello BoundedContext B");
    }

    @PostMapping("/receiveShipment/{id}")
    public void receiveShipment(@PathVariable String id, @RequestParam int amount){
        receiveShipmentUseCase.receiveShipment(new IncomingShipmentCommand(amount, new Warehouse.WarehouseUUID(UUID.fromString(id)), LocalDateTime.now()));
    }

    @PostMapping("/createWarehouse/{id}")
    public ResponseEntity<String> createWarehouse(@PathVariable String id, @RequestParam int capacityInKT) {
        warehouse = new Warehouse(new Warehouse.WarehouseUUID(UUID.fromString(id)), capacityInKT);
        return ResponseEntity.ok("Warehouse created with capacity: " + warehouse);
    }

//    // Endpoint to save stock
//    @PostMapping("/save")
//    public ResponseEntity<String> saveStock(@RequestParam int amount) {
//        try {
//            warehouse.saveStock(amount);
//            return ResponseEntity.ok("Saved " + amount + " KT of stock.");
//        } catch (IllegalArgumentException e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }
//
//    @PostMapping("/sell")
//    public ResponseEntity<String> sellStock(@RequestParam int amount){
//
//        try {
//            warehouse.sellStock(amount);
//            return ResponseEntity.ok("Saved " + amount + " KT of stock.");
//        } catch (IllegalArgumentException e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }

    // Endpoint to get the current stock
    @GetMapping("/currentStock")
    public ResponseEntity<String> getCurrentStock(@RequestParam String uuid) {

        return ResponseEntity.ok("Current stock: " + warehouseCurrentCapacityUseCase.getCurrentCapacity(new Warehouse.WarehouseUUID(UUID.fromString(uuid)))+ " KT");
    }
    // Endpoint to get all warehouse activities
    @GetMapping("/activities")
    public ResponseEntity<Object> getActivities(@RequestParam String uuid) {
        return ResponseEntity.ok(warehouseCurrentCapacityUseCase.getCapacityHistory(new Warehouse.WarehouseUUID(UUID.fromString(uuid))));
//        return ResponseEntity.ok(warehouse.getActivityWindow().getActivities());
    }
}
