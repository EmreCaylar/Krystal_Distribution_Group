package be.kdg.prog6.waterside.adapters.out.repository;

import be.kdg.prog6.waterside.adapters.out.entity.PurchaseOrderJPAEntity;
import be.kdg.prog6.waterside.adapters.out.entity.ShippingOrderJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PurchaseOrderRepo extends JpaRepository<PurchaseOrderJPAEntity, UUID> {
}
