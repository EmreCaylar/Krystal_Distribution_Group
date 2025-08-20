package be.kdg.prog6.waterside.adapters.in.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class PurchaseOrderDto {
    private UUID id;
    private UUID buyerId;
    private List<MaterialLineDTO> materials;
    private LocalDateTime pickUpDateTime;
    private UUID sellerId;

    // Getters and setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(UUID buyerId) {
        this.buyerId = buyerId;
    }

    public List<MaterialLineDTO> getMaterials() {
        return materials;
    }

    public void setMaterials(List<MaterialLineDTO> materials) {
        this.materials = materials;
    }

    public LocalDateTime getPickUpDateTime() {
        return pickUpDateTime;
    }

    public void setPickUpDateTime(LocalDateTime pickUpDateTime) {
        this.pickUpDateTime = pickUpDateTime;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    public PurchaseOrderDto(UUID id, UUID buyerId, List<MaterialLineDTO> materials, LocalDateTime pickUpDateTime, UUID sellerId) {
        this.id = id;
        this.buyerId = buyerId;
        this.materials = materials;
        this.pickUpDateTime = pickUpDateTime;
        this.sellerId = sellerId;
    }

    @Override
    public String toString() {
        return "PurchaseOrderDto{" +
                "id=" + id +
                ", buyerId=" + buyerId +
                ", materials=" + materials +
                ", pickUpDateTime=" + pickUpDateTime +
                ", sellerId=" + sellerId +
                '}';
    }
}
