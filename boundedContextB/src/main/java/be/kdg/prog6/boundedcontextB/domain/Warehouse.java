package be.kdg.prog6.boundedcontextB.domain;

import java.util.UUID;

public class Warehouse {
    UUID warehouseId;
    int capacityInKT;
    int currentStock;


    public Warehouse(UUID warehouseId, int capacityInKT, int currentStock) {
        this.warehouseId = warehouseId;
        this.capacityInKT = capacityInKT;
        this.currentStock = currentStock;
    }
}
