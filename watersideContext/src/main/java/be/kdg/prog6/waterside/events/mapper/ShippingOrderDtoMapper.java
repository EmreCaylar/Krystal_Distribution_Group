package be.kdg.prog6.waterside.events.mapper;


import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.events.ShippingOrderDto;

public class ShippingOrderDtoMapper {

    public static ShippingOrderDto toDto(ShippingOrder shippingOrder) {
        if (shippingOrder == null) return null;

        return new ShippingOrderDto(
                shippingOrder.getShippingOrderId().toString(),
                shippingOrder.getVessel(),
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
