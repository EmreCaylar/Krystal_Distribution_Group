package be.kdg.prog6.waterside.adapters.out.repository;

import be.kdg.prog6.waterside.adapters.out.entity.PurchaseOrderJPAEntity;
import be.kdg.prog6.waterside.adapters.out.entity.ShippingOrderJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ShippingOrderRepo extends JpaRepository<ShippingOrderJPAEntity, UUID> {
    Optional<ShippingOrderJPAEntity> findByPurchaseOrder(PurchaseOrderJPAEntity purchaseOrder);
}
