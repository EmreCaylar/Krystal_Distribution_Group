package be.kdg.prog6.invoicing.adapters.out.db.repository;

import be.kdg.prog6.invoicing.adapters.out.db.entity.LineItemJpaEntity;
import be.kdg.prog6.invoicing.adapters.out.db.entity.PurchaseOrderLineJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrderLineJpaEntity, UUID> {
}
