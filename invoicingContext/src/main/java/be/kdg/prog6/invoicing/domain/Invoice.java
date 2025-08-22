package be.kdg.prog6.invoicing.domain;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class Invoice {
    private final UUID id;
    private final LocalDate startDate;
    private LocalDate endDate;
    private boolean isPaid;
    private Set<LineItem> lineItems = new HashSet<>();
    private final UUID sellerId;

    private Set<PurchaseOrderLine> purchaseOrderLines= new HashSet<>();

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
        BigDecimal totalCharges = lineItems.stream()
                .map(LineItem::getCharge)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalCommissions = purchaseOrderLines.stream()
                .map(PurchaseOrderLine::getTotalCommission)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalCharges.add(totalCommissions);
    }

    public void addPurchaseOrderLine(PurchaseOrderLine line) {
        this.purchaseOrderLines.add(line);
    }
    public void markAsPaid(LocalDate paymentDate) {
        this.isPaid = true;
        this.endDate = paymentDate;
    }

    public void setLineItems(Set<LineItem> lineItems) {
        this.lineItems = lineItems;
    }

    public Set<PurchaseOrderLine> getPurchaseOrderLines() {
        return purchaseOrderLines;
    }

    public void setPurchaseOrderLines(Set<PurchaseOrderLine> purchaseOrderLines) {
        this.purchaseOrderLines = purchaseOrderLines;
    }
    public void addMaterial(String material, double amount, LocalDateTime date, int pricePerTon) {
        LineItem li = new LineItem(material, amount, date, pricePerTon);
        this.addLineItem(li);
    }

    public void sellMaterial(String material, double amount, LocalDateTime date, int pricePerTon) {
        double remainingToSell = amount;

        List<LineItem> openItems = this.lineItems.stream()
                .filter(li -> li.getEndDate() == null &&
                        li.getMaterialName().equalsIgnoreCase(material))
                .sorted(Comparator.comparing(LineItem::getDateOfArrival)) // FIFO
                .toList();

        for (LineItem openItem : openItems) {
            if (remainingToSell <= 0) break;

            double available = openItem.getAmountInTons();

            if (available <= remainingToSell) {
                // Sell full line
                openItem.closeLine(date.toLocalDate());
                remainingToSell -= available;
            } else {
                // Partial sell: close old line and create leftover
                openItem.closeLine(date.toLocalDate());
                double leftover = available - remainingToSell;

                LineItem newLine = new LineItem(material, leftover, date, pricePerTon);
                this.addLineItem(newLine);

                remainingToSell = 0;
            }
        }
    }

    public boolean isPaid() {
        return this.isPaid;
    }

    public Invoice(UUID id, LocalDate startDate, LocalDate endDate, boolean isPaid, UUID sellerId, Set<LineItem> lineItems, Set<PurchaseOrderLine> purchaseOrderLines) {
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

    public Set<LineItem> getLineItems() {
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
