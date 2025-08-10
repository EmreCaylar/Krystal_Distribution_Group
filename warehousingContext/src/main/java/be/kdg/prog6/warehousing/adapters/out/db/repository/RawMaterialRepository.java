package be.kdg.prog6.warehousing.adapters.out.db.repository;

import be.kdg.prog6.warehousing.adapters.out.db.entity.RawMaterialJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RawMaterialRepository extends JpaRepository<RawMaterialJPAEntity, UUID> {
    RawMaterialJPAEntity findByName(String name);
}
