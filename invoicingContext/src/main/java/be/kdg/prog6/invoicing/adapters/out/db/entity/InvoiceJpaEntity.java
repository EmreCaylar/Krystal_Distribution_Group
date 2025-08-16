package be.kdg.prog6.invoicing.adapters.out.db.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(catalog = "invoicing", name = "invoices")
public class InvoiceJpaEntity {

    @Id
    @GeneratedValue
    private UUID uuid;

    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isPaid;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "invoice_id")
    private Set<LineItemJpaEntity> lineItems = new HashSet<>();
    private UUID sellerId = null;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "invoice_id") // foreign key in InvoiceLine table
    private Set<PurchaseOrderLineJpaEntity> purchaseOrders = new HashSet<>();

    public InvoiceJpaEntity(UUID sellerId) {
        this.sellerId = sellerId;
    }

    public InvoiceJpaEntity(LocalDate startDate, UUID sellerId) {
        this.startDate = startDate;
        this.sellerId = sellerId;
        this.isPaid = false;
    }

    public void markAsPaid(LocalDate paymentDate) {
        this.isPaid = true;
        this.endDate = paymentDate;
    }

    public InvoiceJpaEntity() {
    }


    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    public Set<PurchaseOrderLineJpaEntity> getPurchaseOrders() {
        return purchaseOrders;
    }

    public void setPurchaseOrders(Set<PurchaseOrderLineJpaEntity> purchaseOrders) {
        this.purchaseOrders = purchaseOrders;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public Set<LineItemJpaEntity> getLineItems() {
        return lineItems;
    }

    public void setLineItems(Set<LineItemJpaEntity> lineItems) {
        this.lineItems = lineItems;
    }

    public UUID getSellerId() {
        return sellerId;
    }


    public InvoiceJpaEntity(UUID uuid, LocalDate startDate, LocalDate endDate, boolean isPaid, UUID sellerId, Set<LineItemJpaEntity> lineItems, Set<PurchaseOrderLineJpaEntity> purchaseOrders) {
        this.uuid = uuid;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isPaid = isPaid;
        this.sellerId = sellerId;
        this.lineItems = lineItems;
        this.purchaseOrders = purchaseOrders;
    }
}

