package be.kdg.prog6.waterside.adapters.in;
import be.kdg.prog6.waterside.adapters.in.dto.*;
import be.kdg.prog6.waterside.adapters.in.dto.mapper.ShippingOrderDtoMapper;
import be.kdg.prog6.waterside.domain.*;
import be.kdg.prog6.waterside.events.CreatePurchaseOrderCommand;
import be.kdg.prog6.waterside.events.MaterialLineCommand;
import be.kdg.prog6.waterside.events.OperationRequestCommand;
import be.kdg.prog6.waterside.events.ShipArrivalCommand;
import be.kdg.prog6.waterside.ports.in.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/waterside")
public class WatersideController {
    private final RegisterShippingOrderUseCase shippingOrderUseCase;
    private final OperationsUseCase operationsUseCase;
    private final LoadShipUseCase loadShipUseCase;
    private final ShowOrderStatusUseCase showOrderStatusUseCase;
    private final ShipDepartureUseCase shipDepartureUseCase;
    private final CreatePurchaseOrderUseCase createPurchaseOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;

    private static final Logger log = LoggerFactory.getLogger(WatersideController.class);

    public WatersideController(RegisterShippingOrderUseCase shippingOrderUseCase, OperationsUseCase operationsUseCase, LoadShipUseCase loadShipUseCase, ShowOrderStatusUseCase showOrderStatusUseCase, ShipDepartureUseCase shipDepartureUseCase, CreatePurchaseOrderUseCase createPurchaseOrderUseCase, GetOrderUseCase getOrderUseCase) {
        this.shippingOrderUseCase = shippingOrderUseCase;
        this.operationsUseCase = operationsUseCase;
        this.loadShipUseCase = loadShipUseCase;
        this.showOrderStatusUseCase = showOrderStatusUseCase;
        this.shipDepartureUseCase = shipDepartureUseCase;
        this.createPurchaseOrderUseCase = createPurchaseOrderUseCase;
        this.getOrderUseCase = getOrderUseCase;
    }

    @GetMapping("/hello")
    public void sayHelloB(){
        System.out.println("Hello waterside context");
    }

    @PostMapping("/createPO")
    public ResponseEntity<String> createPo(@RequestBody PurchaseOrderDto Po){
        CreatePurchaseOrderCommand command = new CreatePurchaseOrderCommand(
                UUID.randomUUID(),
                Po.getBuyerId(),
                Po.getMaterials().stream().map(material -> new MaterialLineCommand(material.getMaterial(), material.getAmountInTons(), material.getPricePerTonn())).toList(),
                Po.getPickUpDateTime(),
                Po.getSellerId()
        );
        PurchaseOrder purchaseOrder = createPurchaseOrderUseCase.createPurchaseOrder(command);
        if (purchaseOrder == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to create Purchase Order.");
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("We received the purchase order, we await the pick up at "
                        + purchaseOrder.getPickUpDateTime()
                        + ". Your Purchase Order ID is: "
                        + purchaseOrder.getId());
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

    @GetMapping("/purchaseOrders")
    public ResponseEntity<List<PurchaseOrderDto>> getPurchaseOrders(
            @RequestParam(value = "date", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        if (date == null) {
            date = LocalDate.now();
        }
        List<PurchaseOrderDto> pos = new ArrayList<>();

        List<PurchaseOrder> purchaseOrders = getOrderUseCase.getAllPurchaseOrdersOfDate(date);
        List<ShippingOrder> shippingOrders = getOrderUseCase.getAllShippingOrdersOfDate(date);

        Map<UUID, ShippingOrder> shippingOrderMap = shippingOrders.stream()
                .collect(Collectors.toMap(
                        so -> so.getPurchaseOrder().getId(),
                        Function.identity()
                ));

        for (PurchaseOrder po : purchaseOrders) {
            PurchaseOrderDto dto = new PurchaseOrderDto();
            dto.setId(po.getId());
            dto.setBuyerId(po.getBuyer().id());
            dto.setMaterials(po.getMaterials().stream()
                    .map(MaterialLineDTO::fromDomain)
                    .collect(Collectors.toList()));
            dto.setPickUpDateTime(po.getPickUpDateTime());
            dto.setSellerId(po.getSellerId());

            ShippingOrder shippingOrder = shippingOrderMap.get(po.getId());
            if (shippingOrder != null) {
                dto.setShippingOrderDto(ShippingOrderDtoMapper.toDto(shippingOrder));
            }
            pos.add(dto);
        }

        return ResponseEntity.ok(pos);
    }

}
