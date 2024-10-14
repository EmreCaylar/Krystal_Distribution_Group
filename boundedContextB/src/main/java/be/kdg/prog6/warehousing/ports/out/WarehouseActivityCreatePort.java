package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;

public interface WarehouseActivityCreatePort {
    void createWarehouseActivity(Warehouse.WarehouseUUID warehouseUUID, WarehouseActivity warehouseActivity);
}
