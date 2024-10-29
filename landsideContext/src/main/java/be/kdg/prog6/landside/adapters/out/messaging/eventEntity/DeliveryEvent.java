package be.kdg.prog6.landside.adapters.out.messaging.eventEntity;

import java.time.LocalDateTime;
import java.util.UUID;

public class DeliveryEvent {
    UUID DeliveryEventId;
    int amount;
    UUID warehouse;
    LocalDateTime localDateTime;

    public DeliveryEvent(UUID deliveryEventId, int amount, UUID warehouse, LocalDateTime localDateTime) {
        DeliveryEventId = deliveryEventId;
        this.amount = amount;
        this.warehouse = warehouse;
        this.localDateTime = localDateTime;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    public UUID getDeliveryEventId() {
        return DeliveryEventId;
    }

    public void setDeliveryEventId(UUID deliveryEventId) {
        DeliveryEventId = deliveryEventId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public UUID getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(UUID warehouse) {
        this.warehouse = warehouse;
    }

    @Override
    public String toString() {
        return "DeliveryEvent{" +
                "DeliveryEventId=" + DeliveryEventId +
                ", amount=" + amount +
                ", warehouse=" + warehouse +
                ", localDateTime=" + localDateTime +
                '}';
    }
}
