package be.kdg.prog6.invoicing.events;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class PurchaseOrderInvoiceCommand implements Event {
    UUID sellerId;
    UUID buyer;
    BigDecimal totalPrice;
    LocalDateTime date;
    UUID purchaseId;

    @Override
    public String toString() {
        return "PurchaseOrderInvoiceCommand{" +
                "sellerId=" + sellerId +
                ", buyer=" + buyer +
                ", totalPrice=" + totalPrice +
                ", date=" + date +
                '}';
    }

    public PurchaseOrderInvoiceCommand(UUID sellerId, UUID buyer, BigDecimal totalPrice, LocalDateTime date, UUID purchaseId) {
        this.sellerId = sellerId;
        this.buyer = buyer;
        this.totalPrice = totalPrice;
        this.date = date;
        this.purchaseId = purchaseId;
    }

    public UUID getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(UUID purchaseId) {
        this.purchaseId = purchaseId;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    public UUID getBuyer() {
        return buyer;
    }

    public void setBuyer(UUID buyer) {
        this.buyer = buyer;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
