package be.kdg.prog6.warehousing.adapters.in;
import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.ports.in.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import be.kdg.prog6.warehousing.ports.in.WarehouseCurrentCapacityUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/warehousing")
public class WarehousingController {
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
//
//    @PostMapping("/createWarehouse/{id}")
//    public ResponseEntity<String> createWarehouse(@PathVariable String id, @RequestParam int capacityInKT) {
//        warehouse = new Warehouse(new Warehouse.WarehouseUUID(UUID.fromString(id)), capacityInKT);
//        return ResponseEntity.ok("Warehouse created with capacity: " + warehouse);
//    }

//    @PostMapping("/check-capacity")
//    public ResponseEntity<WarehouseCapacityCheckResponse> checkWarehouseCapacity(
//            @RequestBody WarehouseCapacityCheckRequest request) {
//
//        Optional<Warehouse> warehouse = receiveShipmentUseCase.searchWarehouse(new Seller.SellerUUID(UUID.fromString(request.getSellerId())), request.getMaterial());
//
//        if (warehouse.isEmpty()){
//            return ResponseEntity.notFound().build();
//        }
//        double percentage = warehouseCurrentCapacityUseCase.getCurrentCapacityPercentage(warehouse.get().getWarehouseId());
//        boolean isRoom = percentage >= 0.80;
//        WarehouseCapacityCheckResponse response = new WarehouseCapacityCheckResponse(warehouse.get().getWarehouseId(), isRoom);
//        return ResponseEntity.ok(response);
//    }

    @GetMapping("/check-capacity")
    public Map<String, Boolean> checkCapacity(@RequestParam String sellerId, @RequestParam String material) {
        log.error("received: sellerID {}, material {}", sellerId, material);

        Optional<Warehouse> warehouse = receiveShipmentUseCase.searchWarehouse(new Seller.SellerUUID(UUID.fromString(sellerId)), material);
        if (warehouse.isEmpty()) {
            log.error("Warehouse: {}", warehouse);
        }else {
            log.info("Warehouse: {} ", warehouse);
        }
        double percentage = warehouseCurrentCapacityUseCase.getCurrentCapacityPercentage(warehouse.get().getWarehouseId());
        boolean isRoom = percentage >= 0.80;
//        WarehouseCapacityCheckResponse response = new WarehouseCapacityCheckResponse(warehouse.get().getWarehouseId(), isRoom);
//
//        boolean hasSpace = warehouseCurrentCapacityUseCase.getCurrentCapacityPercentage(sellerId);

//        String spaceStatus = hasSpace ? "Available" : "Not Available";

        Map<String, Boolean> response = new HashMap<>();
        response.put(warehouse.get().getWarehouseId().toString(), isRoom);
//        response.put("hasSpace", isRoom);

        return response;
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
    }
}
