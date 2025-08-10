package be.kdg.prog6.warehousing.adapters.out.db.repository;

import be.kdg.prog6.warehousing.adapters.out.db.entity.SellerJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SellerRepository extends JpaRepository<SellerJPAEntity, UUID> {
}
