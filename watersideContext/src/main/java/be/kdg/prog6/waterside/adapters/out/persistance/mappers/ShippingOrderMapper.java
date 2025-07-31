package be.kdg.prog6.waterside.adapters.out.persistance.mappers;

import be.kdg.prog6.waterside.adapters.out.entity.ShippingOrderJPAEntity;
import be.kdg.prog6.waterside.domain.ShippingOrder;

public class ShippingOrderMapper {
    public static ShippingOrderJPAEntity toJPA(ShippingOrder shippingOrder) {
        return new ShippingOrderJPAEntity(
            shippingOrder.getId().uuid(),
            shippingOrder.getVessel(),
            PurchaseOrderMapper.toJPA(shippingOrder.getPurchaseOrder()),
            shippingOrder.getStatus(),
            shippingOrder.isInspectionOperation(),
            shippingOrder.isBunkeringOperation(),
            shippingOrder.getExpectedTimeOfArrival(),
            shippingOrder.getActualTimeOfArrival(),
            shippingOrder.getExpectedTimeOfDeparture(),
            shippingOrder.getActualTimeOfDeparture(),
            shippingOrder.getInspectorSignature(),
            shippingOrder.getSignatureDateTime()
        );
    }

    public static ShippingOrder toDomain(ShippingOrderJPAEntity jpaEntity) {
        return new ShippingOrder(
                new ShippingOrder.ShippingOrderUUID(jpaEntity.getShippingOrderId()),
                jpaEntity.getVesselId(),
                PurchaseOrderMapper.toDomain(jpaEntity.getPurchaseOrder()),
                jpaEntity.getStatus(),
                jpaEntity.isInspectionOperation(),
                jpaEntity.isBunkeringOperation(),
                jpaEntity.getExpectedTimeOfArrival(),
                jpaEntity.getActualTimeOfArrival(),
                jpaEntity.getExpectedTimeOfDeparture(),
                jpaEntity.getActualTimeOfDeparture(),
                jpaEntity.getInspectorSignature(),
                jpaEntity.getSignatureDateTime()

        );
    }
}
