package be.kdg.prog6.landside.adapters.out.db.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(catalog="landside", name = "payloadDeliveryTicket")
public class PayloadDeliveryTicketJPAEntity {
    @Id
    @Column(name = "PDTId", updatable = false, nullable = false)
    UUID PDTId;
    String material;
    LocalDateTime timeOfDelivery;
    UUID warehouseId;
    float weight;

    public PayloadDeliveryTicketJPAEntity() {
    }

    public PayloadDeliveryTicketJPAEntity(UUID PDTId, String material, LocalDateTime timeOfDelivery, UUID warehouseId, float weight) {
        this.PDTId = PDTId;
        this.material = material;
        this.timeOfDelivery = timeOfDelivery;
        this.warehouseId = warehouseId;
        this.weight = weight;
    }

    public PayloadDeliveryTicketJPAEntity(UUID PDTId, String material, LocalDateTime timeOfDelivery, UUID warehouseId) {
        this.PDTId = PDTId;
        this.material = material;
        this.timeOfDelivery = timeOfDelivery;
        this.warehouseId = warehouseId;
    }

    public UUID getPDTId() {
        return PDTId;
    }

    public void setPDTId(UUID PDTId) {
        this.PDTId = PDTId;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public LocalDateTime getTimeOfDelivery() {
        return timeOfDelivery;
    }

    public void setTimeOfDelivery(LocalDateTime timeOfDelivery) {
        this.timeOfDelivery = timeOfDelivery;
    }

    public UUID getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(UUID warehouseId) {
        this.warehouseId = warehouseId;
    }

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }
}
