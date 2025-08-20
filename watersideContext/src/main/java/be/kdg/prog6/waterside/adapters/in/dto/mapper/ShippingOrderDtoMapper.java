package be.kdg.prog6.waterside.adapters.in.dto.mapper;

import be.kdg.prog6.waterside.adapters.in.dto.ShippingOrderDto;
import be.kdg.prog6.waterside.adapters.out.persistance.mappers.PurchaseOrderMapper;
import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.domain.ShippingOrderStatus;

public class ShippingOrderDtoMapper {

    public static ShippingOrderDto toDto(ShippingOrder shippingOrder) {
        if (shippingOrder == null) return null;

        return new ShippingOrderDto(
                shippingOrder.getShippingOrderId().toString(),
                shippingOrder.getVessel(),
                shippingOrder.getPurchaseOrder() != null ? PurchaseOrderDtoMapper.toDto(shippingOrder.getPurchaseOrder()) : null,
                shippingOrder.getStatus() != null ? shippingOrder.getStatus().name() : null,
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
}
