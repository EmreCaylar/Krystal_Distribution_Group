package be.kdg.prog6.invoicing.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.UUID;

public class PurchaseOrderLine {
    private UUID id;
    private UUID sellerId;
    private UUID buyer;
    private BigDecimal totalPrice;
    private LocalDateTime date;
    private UUID purchaseId;
    private BigDecimal totalCommission;

    @Override
    public String toString() {
        return "PurchaseOrderLine{" +
                "id=" + id +
                ", sellerId=" + sellerId +
                ", buyer=" + buyer +
                ", totalPrice=" + totalPrice +
                ", date=" + date +
                ", purchaseId=" + purchaseId +
                '}';
    }

    public PurchaseOrderLine(UUID id, UUID sellerId, UUID buyer, BigDecimal totalPrice, LocalDateTime date, UUID purchaseId) {
        this.id = id;
        this.sellerId = sellerId;
        this.buyer = buyer;
        this.totalPrice = totalPrice;
        this.date = date;
        this.purchaseId = purchaseId;
        this.totalCommission = totalPrice.multiply(BigDecimal.valueOf(0.01))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public UUID getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(UUID purchaseId) {
        this.purchaseId = purchaseId;
    }

    public BigDecimal getTotalCommission() {
        return totalCommission;
    }

    public void setTotalCommission(BigDecimal totalCommission) {
        this.totalCommission = totalCommission;
    }
}
