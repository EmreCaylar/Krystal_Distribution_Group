package be.kdg.prog6.waterside.adapters.out.persistance.mappers;

import be.kdg.prog6.waterside.adapters.out.entity.MaterialLineJPAEntity;
import be.kdg.prog6.waterside.adapters.out.entity.PurchaseOrderJPAEntity;
import be.kdg.prog6.waterside.domain.EnterpriseNumber;
import be.kdg.prog6.waterside.domain.MaterialLine;
import be.kdg.prog6.waterside.domain.PurchaseOrder;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class PurchaseOrderMapper {

    public static PurchaseOrderJPAEntity toJPA(PurchaseOrder purchaseOrder) {
        List<MaterialLineJPAEntity> jpaMaterials = purchaseOrder.getMaterials().stream()
                .map(line -> new MaterialLineJPAEntity(
                        line.material(),
                        line.amountInTons(),
                        line.pricePerTonn(),
                        null // Will be set after construction to avoid circular dependency
                ))
                .collect(Collectors.toList());

        PurchaseOrderJPAEntity jpa = new PurchaseOrderJPAEntity(
                purchaseOrder.getId(),
                purchaseOrder.getBuyer().id(),
                jpaMaterials,
                purchaseOrder.getPickUpDateTime(),
                purchaseOrder.getSellerId()
        );

        // Set back-reference
        jpaMaterials.forEach(line -> line.setPurchaseOrder(jpa));

        return jpa;
    }

    public static PurchaseOrder toDomain(PurchaseOrderJPAEntity jpaEntity) {
        List<MaterialLine> domainLines = jpaEntity.getMaterials().stream()
                .map(line -> new MaterialLine(
                        line.getMaterial(),
                        line.getAmount(),
                        line.getPricePerTonn()
                ))
                .collect(Collectors.toList());

        return new PurchaseOrder(
                jpaEntity.getId(),
                new EnterpriseNumber(jpaEntity.getBuyerEnterpriseNumber()),
                domainLines,
                jpaEntity.getPickUpDateTime(),
                jpaEntity.getSellerId()
        );
    }
}
