package be.kdg.prog6.waterside.domain;

import be.kdg.prog6.waterside.events.LoadingStatus;
import com.fasterxml.jackson.annotation.JsonCreator;

import java.time.LocalDateTime;
import java.util.UUID;

public class ShippingOrder {
    private ShippingOrderUUID shippingOrderId = new ShippingOrderUUID(UUID.randomUUID());
    private UUID vessel;
    private PurchaseOrder purchaseOrder;
    private ShippingOrderStatus status;

    private boolean inspectionOperation;
    private boolean bunkeringOperation;

    private LocalDateTime expectedTimeOfArrival;
    private LocalDateTime actualTimeOfArrival;
    private LocalDateTime expectedTimeOfDeparture;
    private LocalDateTime actualTimeOfDeparture;

    private String inspectorSignature;
    private LocalDateTime signatureDateTime;

    public ShippingOrder() {
    }

    public ShippingOrder(ShippingOrderUUID id, UUID vessel, PurchaseOrder purchaseOrder,
                         ShippingOrderStatus status, boolean inspectionOperation, boolean bunkeringOperation,
                         LocalDateTime expectedTimeOfArrival, LocalDateTime actualTimeOfArrival, LocalDateTime expectedTimeOfDeparture, LocalDateTime actualTimeOfDeparture,
                         String inspectorSignature, LocalDateTime signatureDateTime) {
        shippingOrderId = id;
        this.vessel = vessel;
        this.purchaseOrder = purchaseOrder;
        this.status = status;
        this.inspectionOperation = inspectionOperation;
        this.bunkeringOperation = bunkeringOperation;
        this.expectedTimeOfArrival = expectedTimeOfArrival;
        this.actualTimeOfArrival = actualTimeOfArrival;
        this.expectedTimeOfDeparture = expectedTimeOfDeparture;
        this.actualTimeOfDeparture = actualTimeOfDeparture;
        this.inspectorSignature = inspectorSignature;
        this.signatureDateTime = signatureDateTime;
    }

    public String getInspectorSignature() {
        return inspectorSignature;
    }

    public void performInspection(String inspectorSignature){
        this.inspectionOperation = true;
        this.inspectorSignature = inspectorSignature;
        this.signatureDateTime = LocalDateTime.now();
        this.bunkeringOperation = true;
        this.status = ShippingOrderStatus.READY_FOR_LOADING;
    }

    public void setInspectorSignature(String inspectorSignature) {
        this.inspectorSignature = inspectorSignature;
    }

    public LocalDateTime getSignatureDateTime() {
        return signatureDateTime;
    }

    public void setSignatureDateTime(LocalDateTime signatureDateTime) {
        this.signatureDateTime = signatureDateTime;
    }

    public boolean isReadyToLoad() {
        return inspectionOperation && bunkeringOperation && status == ShippingOrderStatus.READY_FOR_LOADING;
    }

    public void markDeparted() {
        if (!isReadyToLoad()) {
            throw new IllegalStateException("Ship is not ready to depart.");
        }
        this.status = ShippingOrderStatus.DEPARTED;
    }

    public ShippingOrderUUID getShippingOrderId() {
        return shippingOrderId;
    }

    public void setShippingOrderId(ShippingOrderUUID shippingOrderId) {
        this.shippingOrderId = shippingOrderId;
    }

    public LocalDateTime getExpectedTimeOfArrival() {
        return expectedTimeOfArrival;
    }

    public void setExpectedTimeOfArrival(LocalDateTime expectedTimeOfArrival) {
        this.expectedTimeOfArrival = expectedTimeOfArrival;
    }

    public LocalDateTime getActualTimeOfArrival() {
        return actualTimeOfArrival;
    }

    public void setActualTimeOfArrival(LocalDateTime actualTimeOfArrival) {
        this.actualTimeOfArrival = actualTimeOfArrival;
    }

    public LocalDateTime getExpectedTimeOfDeparture() {
        return expectedTimeOfDeparture;
    }

    public void setExpectedTimeOfDeparture(LocalDateTime expectedTimeOfDeparture) {
        this.expectedTimeOfDeparture = expectedTimeOfDeparture;
    }

    public LocalDateTime getActualTimeOfDeparture() {
        return actualTimeOfDeparture;
    }

    public void setActualTimeOfDeparture(LocalDateTime actualTimeOfDeparture) {
        this.actualTimeOfDeparture = actualTimeOfDeparture;
    }

    public ShippingOrderUUID getId() {
        return shippingOrderId;
    }

    public ShippingOrderStatus getStatus() {
        return status;
    }

    public void setStatus(ShippingOrderStatus status) {
        this.status = status;
    }

    public void arrivalRegistration(UUID vessel, PurchaseOrder purchaseOrder, LocalDateTime actualTimeOfArrival){
        this.vessel = vessel;
        this.purchaseOrder = purchaseOrder;
        this.status = ShippingOrderStatus.ARRIVED;
        this.actualTimeOfArrival = actualTimeOfArrival;
        this.expectedTimeOfArrival = purchaseOrder.getPickUpDateTime();
        this.expectedTimeOfDeparture = actualTimeOfArrival.plusHours(2);
    }

    public void setInspectionOperation(boolean inspectionOperation) {
        this.inspectionOperation = inspectionOperation;
    }

    public boolean isInspectionOperation() {
        return inspectionOperation;
    }

    public boolean isBunkeringOperation() {
        return bunkeringOperation;
    }

    public void setBunkeringOperation(boolean bunkeringOperation) {
        this.bunkeringOperation = bunkeringOperation;
    }

    public UUID getVessel() {
        return vessel;
    }

    public PurchaseOrder getPurchaseOrder() {

        return purchaseOrder;
    }

    public void hasArrived() {
        this.status = ShippingOrderStatus.ARRIVED;
    }

    public void setVessel(UUID vessel) {
        this.vessel = vessel;
    }

    public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public boolean isAllowedToDeport() {
        return status == ShippingOrderStatus.READY_FOR_DEPARTURE;
    }

    public record ShippingOrderUUID(UUID uuid) {
        @JsonCreator
        public ShippingOrderUUID(String uuid) {
            this(UUID.fromString(uuid));
        }

        @Override
        public String toString() {
            return uuid.toString();
        }
    }

    @Override
    public String toString() {
        return "ShippingOrder{" +
                "shippingOrderId=" + shippingOrderId +
                ", vessel=" + vessel +
                ", purchaseOrder=" + purchaseOrder +
                ", status=" + status +
                ", inspectionOperation=" + inspectionOperation +
                ", bunkeringOperation=" + bunkeringOperation +
                '}';
    }
    public boolean appointmentCheck(){
        return purchaseOrder.getPickUpDateTime().getDayOfYear() == actualTimeOfArrival.getDayOfYear() &&
                purchaseOrder.getPickUpDateTime().getYear() == actualTimeOfArrival.getYear();
    }


    public void departure(){
        this.actualTimeOfDeparture = LocalDateTime.now();
        this.status = ShippingOrderStatus.DEPARTED;
    }

    public boolean tryDepart() {
        if (!canDepart()) {
            return false;
        }
        this.actualTimeOfDeparture = LocalDateTime.now();
        this.status = ShippingOrderStatus.DEPARTED;
        return true;
    }

    private boolean canDepart() {
        return inspectionOperation && bunkeringOperation;
    }

    public void wrapUpLoading(LoadingStatus loadingStatus) {
        if (loadingStatus == LoadingStatus.SUCCESS) {
            this.status = ShippingOrderStatus.READY_FOR_DEPARTURE;
            this.expectedTimeOfDeparture = LocalDateTime.now().plusHours(2);
        } else {
            this.status = ShippingOrderStatus.ISSUE_DURING_LOADING;
        }
    }
}
