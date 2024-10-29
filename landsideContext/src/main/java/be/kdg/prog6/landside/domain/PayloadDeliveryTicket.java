package be.kdg.prog6.landside.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class PayloadDeliveryTicket {
    UUID PDTId;
    String material;
    LocalDateTime timeOfDelivery;
    UUID warehouseId;

    public PayloadDeliveryTicket(UUID PDTId, String material, LocalDateTime timeOfDelivery, UUID warehouseId) {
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
}
