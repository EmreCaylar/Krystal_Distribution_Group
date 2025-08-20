package be.kdg.prog6.warehousing.adapters.in;
import be.kdg.prog6.warehousing.adapters.in.dto.WarehouseDto;
import be.kdg.prog6.warehousing.adapters.in.dto.WarehouseDtoMapper;
import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.events.commands.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.ports.in.GetWarehousesUseCase;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import be.kdg.prog6.warehousing.ports.in.WarehouseCurrentCapacityUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/warehousing")
public class WarehousingController {
    private ReceiveShipmentUseCase receiveShipmentUseCase;
    private WarehouseCurrentCapacityUseCase warehouseCurrentCapacityUseCase;
    private GetWarehousesUseCase warehousesUseCase;

    public WarehousingController(ReceiveShipmentUseCase receiveShipmentUseCase, WarehouseCurrentCapacityUseCase warehouseCurrentCapacityUseCase, GetWarehousesUseCase warehousesUseCase) {
        this.receiveShipmentUseCase = receiveShipmentUseCase;
        this.warehouseCurrentCapacityUseCase = warehouseCurrentCapacityUseCase;
        this.warehousesUseCase = warehousesUseCase;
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

    @GetMapping("/check-capacity")
    public Map<UUID, Boolean> checkCapacity(@RequestParam String sellerId, @RequestParam String material) {
        log.debug("received: sellerID {}, material {}", sellerId, material);

        Optional<Warehouse> warehouse = receiveShipmentUseCase.searchWarehouse(new Seller.SellerUUID(UUID.fromString(sellerId)), material);
        double percentage = warehouseCurrentCapacityUseCase.getCurrentCapacityPercentage(warehouse.get().getWarehouseId());
        log.debug("% space: {}", percentage);
        boolean roomForMore = percentage <= 0.80;
        log.debug("enough room: {}", roomForMore);

        Map<UUID, Boolean> response = new HashMap<>();
        response.put(warehouse.get().getWarehouseId().uuid(), roomForMore);

        return response;
    }

    // Endpoint to save stock
    @PostMapping("/save")
    public ResponseEntity<String> saveStock(@RequestParam int amount, @RequestParam String warehouseUUID) {
        try {
            receiveShipmentUseCase.receiveShipment(new IncomingShipmentCommand(amount, new Warehouse.WarehouseUUID(UUID.fromString(warehouseUUID)), LocalDateTime.now()));
            return ResponseEntity.ok("Saved " + amount + " KT of stock.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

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
    @GetMapping("/warehouses")
    public ResponseEntity<List<WarehouseDto>> getWarehouses() {
        List<WarehouseDto> dtos = warehousesUseCase.getAllWarehouses().stream()
                .map(WarehouseDtoMapper::toDto)
                .toList();
        log.error("dto {}", dtos);
        return ResponseEntity.ok(dtos);
    }
}
