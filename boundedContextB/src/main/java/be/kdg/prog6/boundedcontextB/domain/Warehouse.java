package be.kdg.prog6.boundedcontextB.domain;

import java.util.UUID;

public class Warehouse {
    private UUID warehouseId = UUID.randomUUID();
    private int capacityInKT;
    private int currentStock;
    private ActivityWindow activityWindow;


    public Warehouse(UUID warehouseId, int capacityInKT, int currentStock) {
        this.warehouseId = warehouseId;
        this.capacityInKT = capacityInKT;
        this.currentStock = currentStock;
    }

    public Warehouse() {
    }

    public UUID getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(UUID warehouseId) {
        this.warehouseId = warehouseId;
    }

    public int getCapacityInKT() {
        return capacityInKT;
    }

    public void setCapacityInKT(int capacityInKT) {
        this.capacityInKT = capacityInKT;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(int currentStock) {
        this.currentStock = currentStock;
    }

    @Override
    public String toString() {
        return "Warehouse{" +
                "warehouseId=" + warehouseId +
                ", capacityInKT=" + capacityInKT +
                ", currentStock=" + currentStock +
                '}';
    }
}
