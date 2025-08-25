package be.kdg.prog6.landside.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class PayloadDeliveryTicket {
    UUID PDTId;
    String material;
    LocalDateTime timeOfDelivery;
    UUID warehouseId;
    float amount;

    public PayloadDeliveryTicket() {
    }

    public PayloadDeliveryTicket(UUID PDTId, String material, LocalDateTime timeOfDelivery, UUID warehouseId, float amount) {
        this.PDTId = PDTId;
        this.material = material;
        this.timeOfDelivery = timeOfDelivery;
        this.warehouseId = warehouseId;
        this.amount = amount;
    }

    public PayloadDeliveryTicket(UUID PDTId, String material, LocalDateTime timeOfDelivery, UUID warehouseId) {
        this.PDTId = PDTId;
        this.material = material;
        this.timeOfDelivery = timeOfDelivery;
        this.warehouseId = warehouseId;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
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
    public void recordWeight(float weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be positive.");
        }
        this.amount = weight;
    }

    public void setWarehouseId(UUID warehouseId) {
        this.warehouseId = warehouseId;
    }

    @Override
    public String toString() {
        return "PayloadDeliveryTicket{" +
                "material='" + material + '\'' +
                ", timeOfDelivery=" + timeOfDelivery +
                ", warehouseId=" + warehouseId +
                ", PDTId=" + PDTId +
                '}';
    }
}
