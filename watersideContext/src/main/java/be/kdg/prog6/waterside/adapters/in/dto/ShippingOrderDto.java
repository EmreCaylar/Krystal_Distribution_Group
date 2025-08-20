package be.kdg.prog6.waterside.adapters.in.dto;


import java.time.LocalDateTime;
import java.util.UUID;

public class ShippingOrderDto {
    private String shippingOrderId;
    private UUID vessel;
    private PurchaseOrderDto purchaseOrder;
    private String status;

    private boolean inspectionOperation;
    private boolean bunkeringOperation;

    private LocalDateTime expectedTimeOfArrival;
    private LocalDateTime actualTimeOfArrival;
    private LocalDateTime expectedTimeOfDeparture;
    private LocalDateTime actualTimeOfDeparture;

    private String inspectorSignature;
    private LocalDateTime signatureDateTime;

    public ShippingOrderDto() {}

    public ShippingOrderDto(String shippingOrderId, UUID vessel, PurchaseOrderDto purchaseOrderId, String status,
                            boolean inspectionOperation, boolean bunkeringOperation,
                            LocalDateTime expectedTimeOfArrival, LocalDateTime actualTimeOfArrival,
                            LocalDateTime expectedTimeOfDeparture, LocalDateTime actualTimeOfDeparture,
                            String inspectorSignature, LocalDateTime signatureDateTime) {
        this.shippingOrderId = shippingOrderId;
        this.vessel = vessel;
        this.purchaseOrder = purchaseOrderId;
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

    // Getters and setters
    public String getShippingOrderId() { return shippingOrderId; }
    public void setShippingOrderId(String shippingOrderId) { this.shippingOrderId = shippingOrderId; }

    public UUID getVessel() { return vessel; }
    public void setVessel(UUID vessel) { this.vessel = vessel; }

    public PurchaseOrderDto getPurchaseOrder() { return purchaseOrder; }
    public void setPurchaseOrder(PurchaseOrderDto purchaseOrder) { this.purchaseOrder = purchaseOrder; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isInspectionOperation() { return inspectionOperation; }
    public void setInspectionOperation(boolean inspectionOperation) { this.inspectionOperation = inspectionOperation; }

    public boolean isBunkeringOperation() { return bunkeringOperation; }
    public void setBunkeringOperation(boolean bunkeringOperation) { this.bunkeringOperation = bunkeringOperation; }

    public LocalDateTime getExpectedTimeOfArrival() { return expectedTimeOfArrival; }
    public void setExpectedTimeOfArrival(LocalDateTime expectedTimeOfArrival) { this.expectedTimeOfArrival = expectedTimeOfArrival; }

    public LocalDateTime getActualTimeOfArrival() { return actualTimeOfArrival; }
    public void setActualTimeOfArrival(LocalDateTime actualTimeOfArrival) { this.actualTimeOfArrival = actualTimeOfArrival; }

    public LocalDateTime getExpectedTimeOfDeparture() { return expectedTimeOfDeparture; }
    public void setExpectedTimeOfDeparture(LocalDateTime expectedTimeOfDeparture) { this.expectedTimeOfDeparture = expectedTimeOfDeparture; }

    public LocalDateTime getActualTimeOfDeparture() { return actualTimeOfDeparture; }
    public void setActualTimeOfDeparture(LocalDateTime actualTimeOfDeparture) { this.actualTimeOfDeparture = actualTimeOfDeparture; }

    public String getInspectorSignature() { return inspectorSignature; }
    public void setInspectorSignature(String inspectorSignature) { this.inspectorSignature = inspectorSignature; }

    public LocalDateTime getSignatureDateTime() { return signatureDateTime; }
    public void setSignatureDateTime(LocalDateTime signatureDateTime) { this.signatureDateTime = signatureDateTime; }

    @Override
    public String toString() {
        return "ShippingOrderDto{" +
                "shippingOrderId='" + shippingOrderId + '\'' +
                ", vessel=" + vessel +
                ", purchaseOrder=" + purchaseOrder +
                ", status='" + status + '\'' +
                ", inspectionOperation=" + inspectionOperation +
                ", bunkeringOperation=" + bunkeringOperation +
                ", expectedTimeOfArrival=" + expectedTimeOfArrival +
                ", actualTimeOfArrival=" + actualTimeOfArrival +
                ", expectedTimeOfDeparture=" + expectedTimeOfDeparture +
                ", actualTimeOfDeparture=" + actualTimeOfDeparture +
                ", inspectorSignature='" + inspectorSignature + '\'' +
                ", signatureDateTime=" + signatureDateTime +
                '}';
    }
}
