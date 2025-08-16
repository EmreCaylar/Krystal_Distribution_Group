package be.kdg.prog6.invoicing.domain;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
public class Invoice {
    private final UUID id;
    private final LocalDate startDate;
    private LocalDate endDate;
    private boolean isPaid;
    private List<LineItem> lineItems = new ArrayList<>();
    private final UUID sellerId;

    private List<PurchaseOrderLine> purchaseOrderLines = new ArrayList<>();

    public Invoice(LocalDate startDate, UUID sellerId) {
        this.id = UUID.randomUUID();
        this.startDate = startDate;
        this.sellerId = sellerId;
        this.isPaid = false;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void addLineItem(LineItem item) {
        this.lineItems.add(item);
    }

    public BigDecimal getTotal() {
        return lineItems.stream()
                .map(LineItem::getCharge)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void addPurchaseOrderLine(PurchaseOrderLine line) {
        this.purchaseOrderLines.add(line);
    }
    public void markAsPaid(LocalDate paymentDate) {
        this.isPaid = true;
        this.endDate = paymentDate;
    }

    public void setLineItems(List<LineItem> lineItems) {
        this.lineItems = lineItems;
    }

    public List<PurchaseOrderLine> getPurchaseOrderLines() {
        return purchaseOrderLines;
    }

    public void setPurchaseOrderLines(List<PurchaseOrderLine> purchaseOrderLines) {
        this.purchaseOrderLines = purchaseOrderLines;
    }

    public boolean isPaid() {
        return this.isPaid;
    }

    public Invoice(UUID id, LocalDate startDate, LocalDate endDate, boolean isPaid, UUID sellerId, List<LineItem> lineItems, List<PurchaseOrderLine> purchaseOrderLines) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isPaid = isPaid;
        this.sellerId = sellerId;
        this.lineItems = lineItems;
        this.purchaseOrderLines = purchaseOrderLines;
    }


    public UUID getId() {
        return id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public List<LineItem> getLineItems() {
        return lineItems;
    }

    public BigDecimal calculateTotal() {
        return lineItems.stream()
                .map(li -> li.getCharge() != null ? li.getCharge() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }



    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", sellerId=" + sellerId +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", isPaid=" + isPaid +
                ", lineItems=" + lineItems +
                '}';
    }

}
