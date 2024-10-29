package be.kdg.prog6.warehousing.adapters.in.messaging.eventEntities;

import java.util.UUID;

public class WarehouseEvent {
    UUID warehouseId;
    boolean hasSpace;

    public UUID getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(UUID warehouseId) {
        this.warehouseId = warehouseId;
    }

    public WarehouseEvent(UUID warehouseId, boolean hasSpace) {
        this.warehouseId = warehouseId;
        this.hasSpace = hasSpace;
    }

    public boolean isHasSpace() {
        return hasSpace;
    }

    public void setHasSpace(boolean hasSpace) {
        this.hasSpace = hasSpace;
    }

    @Override
    public String toString() {
        return "WarehouseEvent{" +
                "warehouseId=" + warehouseId +
                ", hasSpace=" + hasSpace +
                '}';
    }
}
