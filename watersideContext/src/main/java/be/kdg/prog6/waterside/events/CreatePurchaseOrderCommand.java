package be.kdg.prog6.waterside.events;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class CreatePurchaseOrderCommand {
    private UUID id;
    private UUID buyerId;
    private List<MaterialLineCommand> materials;
    private LocalDateTime pickUpDateTime;
    private UUID sellerId;

    public CreatePurchaseOrderCommand(UUID id, UUID buyerId, List<MaterialLineCommand> materials, LocalDateTime pickUpDateTime, UUID sellerId) {
        this.id = id;
        this.buyerId = buyerId;
        this.materials = materials;
        this.pickUpDateTime = pickUpDateTime;
        this.sellerId = sellerId;
    }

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

    public List<MaterialLineCommand> getMaterials() {
        return materials;
    }

    public void setMaterials(List<MaterialLineCommand> materials) {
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
}

