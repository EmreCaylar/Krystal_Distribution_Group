package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.domain.Warehouse;

import java.util.Optional;

public interface WarehouseLoadPort {
    Optional<Warehouse> LoadWarehouseOfId(Warehouse.WarehouseUUID warehouseUUID);
}
