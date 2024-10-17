package be.kdg.prog6.warehousing.adapters.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WarehouseRepository extends JpaRepository<WarehouseJPAEntity, UUID> {
    List<WarehouseJPAEntity> findWarehouseJPAEntityByOwnedByAndMaterial(Optional<SellerJPAEntity> sellerEntity, RawMaterialJPAEntity rawMaterial);
}
