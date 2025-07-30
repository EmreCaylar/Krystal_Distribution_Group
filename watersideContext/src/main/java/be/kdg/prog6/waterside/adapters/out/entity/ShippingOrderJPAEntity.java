package be.kdg.prog6.waterside.adapters.out.entity;

import be.kdg.prog6.waterside.domain.*;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "shipping_order", catalog = "waterside")
public class ShippingOrderJPAEntity {

    @Id
    @Column(name = "shipping_order_id", nullable = false, updatable = false)
    private UUID shippingOrderId;

    @Column(name = "vessel_id", nullable = false)
    private UUID vesselId;

    @OneToOne
    private PurchaseOrderJPAEntity purchaseOrder;

    private ShippingOrderStatus status;
    private boolean inspectionOperation;
    private boolean bunkeringOperation;

    // Constructors
    protected ShippingOrderJPAEntity() {
        // Required by JPA
    }

    public ShippingOrderJPAEntity(UUID shippingOrderId, UUID vesselId, PurchaseOrderJPAEntity purchaseOrder,
                                  ShippingOrderStatus status, boolean inspectionOperation, boolean bunkeringOperation) {
        this.shippingOrderId = shippingOrderId;
        this.vesselId = vesselId;
        this.purchaseOrder = purchaseOrder;
        this.status = status;
        this.inspectionOperation = inspectionOperation;
        this.bunkeringOperation = bunkeringOperation;
    }

    public void setShippingOrderId(UUID shippingOrderId) {
        this.shippingOrderId = shippingOrderId;
    }

    public void setVesselId(UUID vesselId) {
        this.vesselId = vesselId;
    }

    public void setPurchaseOrderId(PurchaseOrderJPAEntity purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public ShippingOrderStatus getStatus() {
        return status;
    }

    public void setStatus(ShippingOrderStatus status) {
        this.status = status;
    }

    public boolean isInspectionOperation() {
        return inspectionOperation;
    }

    public void setInspectionOperation(boolean inspectionOperation) {
        this.inspectionOperation = inspectionOperation;
    }

    public boolean isBunkeringOperation() {
        return bunkeringOperation;
    }

    public void setBunkeringOperation(boolean bunkeringOperation) {
        this.bunkeringOperation = bunkeringOperation;
    }

    // Getters
    public UUID getShippingOrderId() {
        return shippingOrderId;
    }

    public UUID getVesselId() {
        return vesselId;
    }

    public PurchaseOrderJPAEntity getPurchaseOrder() {
        return purchaseOrder;
    }
}
