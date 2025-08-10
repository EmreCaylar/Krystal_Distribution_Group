package be.kdg.prog6.warehousing.adapters.out.db.repository;

import be.kdg.prog6.warehousing.adapters.out.db.entity.WarehouseJPAActivity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WarehouseActivityRepository extends JpaRepository<WarehouseJPAActivity, UUID> {

    List<WarehouseJPAActivity> findByWarehouse(UUID warehouseUUID);
//    Optional<WarehouseJPAActivity>
}
