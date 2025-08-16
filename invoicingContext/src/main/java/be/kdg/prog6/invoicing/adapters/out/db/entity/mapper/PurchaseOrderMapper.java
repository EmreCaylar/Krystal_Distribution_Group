package be.kdg.prog6.invoicing.adapters.out.db.entity.mapper;

import be.kdg.prog6.invoicing.adapters.out.db.entity.LineItemJpaEntity;
import be.kdg.prog6.invoicing.adapters.out.db.entity.PurchaseOrderLineJpaEntity;
import be.kdg.prog6.invoicing.domain.LineItem;
import be.kdg.prog6.invoicing.domain.PurchaseOrderLine;

public class PurchaseOrderMapper {
    public static PurchaseOrderLine toDomain(PurchaseOrderLineJpaEntity purchaseOrderLineJpaEntity){
        return new PurchaseOrderLine(
                purchaseOrderLineJpaEntity.getId(),
                purchaseOrderLineJpaEntity.getSellerId(),
                purchaseOrderLineJpaEntity.getBuyer(),
                purchaseOrderLineJpaEntity.getTotalPrice(),
                purchaseOrderLineJpaEntity.getDate(),
                purchaseOrderLineJpaEntity.getPurchaseId()

        );
    }
    public static PurchaseOrderLineJpaEntity toJPA(PurchaseOrderLine purchaseOrderLine){
        return new PurchaseOrderLineJpaEntity(
                purchaseOrderLine.getId(),
                purchaseOrderLine.getSellerId(),
                purchaseOrderLine.getBuyer(),
                purchaseOrderLine.getTotalPrice(),
                purchaseOrderLine.getDate(),
                purchaseOrderLine.getPurchaseId()
        );
    }
}
