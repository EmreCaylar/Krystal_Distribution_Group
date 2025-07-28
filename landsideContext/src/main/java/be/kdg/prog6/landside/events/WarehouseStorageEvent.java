package be.kdg.prog6.landside.events;

import java.util.UUID;

public class WarehouseStorageEvent implements Event {
    UUID appointmentId;
    UUID warehouseId;
    boolean hasSpace;

    public UUID getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(UUID warehouseId) {
        this.warehouseId = warehouseId;
    }

    public UUID getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(UUID appointmentId) {
        this.appointmentId = appointmentId;
    }

    public WarehouseStorageEvent(UUID appointmentId, UUID warehouseId, boolean hasSpace) {
        this.appointmentId = appointmentId;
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
                "appointmentId=" + appointmentId +
                ", warehouseId=" + warehouseId +
                ", hasSpace=" + hasSpace +
                '}';
    }
}
