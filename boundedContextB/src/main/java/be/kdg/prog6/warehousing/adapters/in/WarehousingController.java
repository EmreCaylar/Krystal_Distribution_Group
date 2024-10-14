package be.kdg.prog6.warehousing.adapters.in;

import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.ports.in.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/warehousing")
public class WarehousingController {
    private Warehouse warehouse;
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

    @PostMapping("/createWarehouse")
    public ResponseEntity<String> createWarehouse(@RequestParam int capacityInKT) {
        warehouse = new Warehouse(UUID.randomUUID(), capacityInKT);
        return ResponseEntity.ok("Warehouse created with capacity: " + warehouse + " KT");
    }

    // Endpoint to save stock
    @PostMapping("/save")
    public ResponseEntity<String> saveStock(@RequestParam int amount) {
        try {
            warehouse.saveStock(amount);
            return ResponseEntity.ok("Saved " + amount + " KT of stock.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/sell")
    public ResponseEntity<String> sellStock(@RequestParam int amount){

        try {
            warehouse.sellStock(amount);
            return ResponseEntity.ok("Saved " + amount + " KT of stock.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    // Endpoint to get the current stock
    @GetMapping("/currentStock")
    public ResponseEntity<String> getCurrentStock() {
        if (warehouse == null) {
            return ResponseEntity.badRequest().body("No warehouse created.");
        }
        return ResponseEntity.ok("Current stock: " + warehouse.getCurrentStock() + " KT");
    }
    // Endpoint to get all warehouse activities
    @GetMapping("/activities")
    public ResponseEntity<Object> getActivities() {
        if (warehouse == null) {
            return ResponseEntity.badRequest().body("No warehouse created.");
        }
        return ResponseEntity.ok(warehouse.getActivityWindow().getActivities());
    }
}
