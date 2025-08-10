package be.kdg.prog6.warehousing.adapters.out.db.repository;

import be.kdg.prog6.warehousing.adapters.out.db.entity.RawMaterialJPAEntity;
import be.kdg.prog6.warehousing.adapters.out.db.entity.SellerJPAEntity;
import be.kdg.prog6.warehousing.adapters.out.db.entity.WarehouseJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WarehouseRepository extends JpaRepository<WarehouseJPAEntity, UUID> {
    List<WarehouseJPAEntity> findWarehouseJPAEntityByOwnedByAndMaterial(Optional<SellerJPAEntity> sellerEntity, RawMaterialJPAEntity rawMaterial);
}
