package be.kdg.prog6.waterside.domain;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class PurchaseOrder {
    private final UUID id;
    private final EnterpriseNumber buyer;
    private final List<MaterialLine> materials;
    private LocalDateTime pickUpDateTime = LocalDateTime.now();
    private UUID sellerId;

    public PurchaseOrder(UUID id, EnterpriseNumber buyer, List<MaterialLine> materials) {
        this.id = id;
        this.buyer = buyer;
        this.materials = materials;
    }

   public PurchaseOrder(UUID id, EnterpriseNumber buyer, List<MaterialLine> materials, LocalDateTime pickUpDateTime, UUID sellerId) {
        this.id = id;
        this.buyer = buyer;
        this.materials = materials;
        this.pickUpDateTime = pickUpDateTime;
        this.sellerId = sellerId;
    }

    public LocalDateTime getPickUpDateTime() {
        return pickUpDateTime;
    }

    public void setPickUpDateTime(LocalDateTime pickUpDateTime) {
        this.pickUpDateTime = pickUpDateTime;
    }

    public UUID getId() {
        return id;
    }

    public EnterpriseNumber getBuyer() {
        return buyer;
    }

    public List<MaterialLine> getMaterials() {
        return materials;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    @Override
    public String toString() {
        return "PurchaseOrder{" +
                "id=" + id +
                ", buyer=" + buyer +
                ", materials=" + materials +
                ", pickUpDateTime=" + pickUpDateTime +
                ", sellerId=" + sellerId +
                '}';
    }
}
