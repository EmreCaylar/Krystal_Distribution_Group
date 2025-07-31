package be.kdg.prog6.waterside.adapters.out.entity;

import be.kdg.prog6.waterside.domain.*;
import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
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

    private LocalDateTime expectedTimeOfArrival;
    private LocalDateTime actualTimeOfArrival;
    private LocalDateTime expectedTimeOfDeparture;
    private LocalDateTime actualTimeOfDeparture;

    private String inspectorSignature;
    private LocalDateTime signatureDateTime;

    // Constructors
    protected ShippingOrderJPAEntity() {
        // Required by JPA
    }

    public ShippingOrderJPAEntity(UUID shippingOrderId, UUID vesselId, PurchaseOrderJPAEntity purchaseOrder,
                                  ShippingOrderStatus status, boolean inspectionOperation, boolean bunkeringOperation,
                                  LocalDateTime expectedTimeOfArrival, LocalDateTime actualTimeOfArrival, LocalDateTime expectedTimeOfDeparture, LocalDateTime actualTimeOfDeparture,
                                  String inspectorSignature, LocalDateTime signatureDateTime){
        this.shippingOrderId = shippingOrderId;
        this.vesselId = vesselId;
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

    public void setInspectorSignature(String inspectorSignature) {
        this.inspectorSignature = inspectorSignature;
    }

    public LocalDateTime getSignatureDateTime() {
        return signatureDateTime;
    }

    public void setSignatureDateTime(LocalDateTime signatureDateTime) {
        this.signatureDateTime = signatureDateTime;
    }

    public void setPurchaseOrder(PurchaseOrderJPAEntity purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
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
