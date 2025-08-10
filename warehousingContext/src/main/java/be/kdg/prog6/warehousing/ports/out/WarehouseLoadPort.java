package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public interface WarehouseLoadPort {
    Optional<Warehouse> LoadWarehouseOfId(Warehouse.WarehouseUUID warehouseUUID);
    List<Warehouse> LoadWarehouseOfIdWithMaterial(Seller.SellerUUID sellerUUID, String material);
    Map<UUID, List<Warehouse>> LoadAllAndMap();
}
