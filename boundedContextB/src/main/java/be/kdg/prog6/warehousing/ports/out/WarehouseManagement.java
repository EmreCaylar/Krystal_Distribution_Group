package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.adapters.out.db.WarehouseJPAEntity;

import java.util.Optional;
import java.util.UUID;

public interface WarehouseManagement {
    Optional<WarehouseJPAEntity> findById(UUID id);
}
