package be.kdg.prog6.waterside.domain;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.UUID;

public class ShippingOrder {
    private ShippingOrderUUID shippingOrderId = new ShippingOrderUUID(UUID.randomUUID());
    private UUID vessel;
    private PurchaseOrder purchaseOrder;
    private ShippingOrderStatus status;
    private boolean inspectionOperation;
    private boolean bunkeringOperation;

    public ShippingOrder() {
    }

    public ShippingOrder(ShippingOrderUUID id, UUID vessel, PurchaseOrder purchaseOrder, ShippingOrderStatus status, boolean inspectionOperation, boolean bunkeringOperation) {
        shippingOrderId = id;
        this.vessel = vessel;
        this.purchaseOrder = purchaseOrder;
        this.status = status;
        this.inspectionOperation = inspectionOperation;
        this.bunkeringOperation = bunkeringOperation;
    }

    public boolean isReadyToLoad() {
        return inspectionOperation && bunkeringOperation;
    }

    public void markDeparted() {
        if (!isReadyToLoad()) {
            throw new IllegalStateException("Ship is not ready to depart.");
        }
        this.status = ShippingOrderStatus.DEPARTED;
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

    public void registration(UUID vessel, PurchaseOrder purchaseOrder){
        this.vessel = vessel;
        this.purchaseOrder = purchaseOrder;
        this.status = ShippingOrderStatus.ARRIVED;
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
}
