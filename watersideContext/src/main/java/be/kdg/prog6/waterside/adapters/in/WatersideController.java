package be.kdg.prog6.waterside.adapters.in;
import be.kdg.prog6.waterside.adapters.in.dto.OperationRequestDto;
import be.kdg.prog6.waterside.adapters.in.dto.ShipArrivalDto;
import be.kdg.prog6.waterside.domain.*;
import be.kdg.prog6.waterside.events.OperationRequestCommand;
import be.kdg.prog6.waterside.events.ShipArrivalCommand;
import be.kdg.prog6.waterside.ports.in.*;
import be.kdg.prog6.waterside.ports.out.PurchaseOrderSavePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/waterside")
public class WatersideController {
    private final RegisterShippingOrderUseCase shippingOrderUseCase;
//    TODO: remove port line
    private final PurchaseOrderSavePort purchaseOrderSavePort;
    private final OperationsUseCase operationsUseCase;
    private final LoadShipUseCase loadShipUseCase;
    private final ShowOrderStatusUseCase showOrderStatusUseCase;
    private final ShipDepartureUseCase shipDepartureUseCase;


    private static final Logger log = LoggerFactory.getLogger(WatersideController.class);

    public WatersideController(RegisterShippingOrderUseCase shippingOrderUseCase, PurchaseOrderSavePort purchaseOrderSavePort, OperationsUseCase operationsUseCase, LoadShipUseCase loadShipUseCase, ShowOrderStatusUseCase showOrderStatusUseCase, ShipDepartureUseCase shipDepartureUseCase) {
        this.shippingOrderUseCase = shippingOrderUseCase;
        this.purchaseOrderSavePort = purchaseOrderSavePort;
        this.operationsUseCase = operationsUseCase;
        this.loadShipUseCase = loadShipUseCase;
        this.showOrderStatusUseCase = showOrderStatusUseCase;
        this.shipDepartureUseCase = shipDepartureUseCase;
    }

    @GetMapping("/hello")
    public void sayHelloB(){
        System.out.println("Hello waterside context");
    }

    /**
     * This endpoint is used to create a Purchase Order for testing purposes.
     * It simulates the creation of a Purchase Order with predefined materials.
     * @param PoNr The Purchase Order number as a String (UUID format).
     * @return ResponseEntity with status CREATED and a message indicating success.
     */
    @PostMapping("/createPO")
    public ResponseEntity<String> createPo(@RequestParam String PoNr){
        purchaseOrderSavePort.savePurchaseOrder(
                new PurchaseOrder(
                        UUID.fromString(PoNr),
                        new EnterpriseNumber(UUID.randomUUID()),
                        List.of((new MaterialLine("CEMENT", 5, 12.5f)), new MaterialLine("GYPSIUM", 200, 2.5f)),
                        LocalDateTime.now(),// Assuming materials are not needed for this example
                        UUID.fromString("b239f3d4-1c24-4a78-8dd3-3bb21f78e203")
                ));
        return ResponseEntity.status(HttpStatus.CREATED).body("we received the ShipArrivalRequest  everything is ok...");
    }

    @PostMapping
    public ResponseEntity<String> dockedShip(@RequestBody ShipArrivalDto dto){
        ShipArrivalCommand arrivalCommand = new ShipArrivalCommand(UUID.fromString(dto.vesselId()) , UUID.fromString(dto.purchaseOrderId()) , LocalDateTime.now());
        try{
            ShippingOrder shippingOrder = shippingOrderUseCase.register(arrivalCommand);
            return ResponseEntity.status(HttpStatus.CREATED).body("Ship arrival saved successfully. Shipping Order ID: " + shippingOrder.getId() + ". Please proceed with the inspection and bunkering process.");
        }
        catch (Exception e){
            log.error("Error while registering shipping order: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error while processing the request: " + e.getMessage());
        }
    }

    @PostMapping("/inspectionBunkeringProcess")
    public ResponseEntity<String> inspectionAndBunkering(@RequestBody OperationRequestDto requestDto) {
        OperationRequestCommand operationRequestCommand = new OperationRequestCommand(UUID.fromString(requestDto.shippingOrderId()), requestDto.inspectorSignature(), LocalDateTime.now());

        if (operationsUseCase.startBunkeringAndInspection(operationRequestCommand)) {
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("Inspection and bunkering operations completed successfully ");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong during bunkering and inspection operations. Please try again later.");
        }
    }

    @PostMapping("load")
    public ResponseEntity<String> loadRequestedMaterials(@RequestParam String shippingOrderId) {
        UUID shippingOrderUUID;
        try {
            shippingOrderUUID = UUID.fromString(shippingOrderId); // Validate UUID format
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid shipping order ID format.");
        }
        try {
            loadShipUseCase.loadShipUseCase(shippingOrderUUID);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("Loading requested materials.");
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong during bunkering and inspection operations. Please try again later. (error message: " + e.getMessage() + ")");
        }
    }

    @GetMapping
    public ResponseEntity<String> getShippingOrderStatus(@RequestParam String shippingOrderId) {
        UUID shippingOrderUUID;
        try {
            shippingOrderUUID = UUID.fromString(shippingOrderId); // Validate UUID format
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid shipping order ID format.");
        }
        ShippingOrder shippingOrder = showOrderStatusUseCase.getShippingOrder(shippingOrderUUID);
        if (shippingOrder.getStatus() == ShippingOrderStatus.READY_FOR_DEPARTURE) {
            return ResponseEntity.status(HttpStatus.OK).body("ShippingOrder found, and ready for departure");
        } else {
            return ResponseEntity.status(HttpStatus.OK).body("Shipping order fetched successfully, but something went wrong during loading of the ship.");
        }
    }

    @PostMapping("/{shippingOrderId}/requestDeparture")
    public ResponseEntity<String> requestShipDeparture(@PathVariable String shippingOrderId) {
        UUID shippingOrderUUID;
        try {
            shippingOrderUUID = UUID.fromString(shippingOrderId); // Validate UUID format
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid shipping order ID format.");
        }
        if (shipDepartureUseCase.isAllowedToDepart(shippingOrderUUID)){
            return ResponseEntity.status(HttpStatus.OK).body("the Ship is allowed to leave  ");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("this ship is not allowed to leave.");
        }

    }

}
