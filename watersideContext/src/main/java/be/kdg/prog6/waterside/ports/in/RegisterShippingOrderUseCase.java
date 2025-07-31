package be.kdg.prog6.waterside.ports.in;

import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.events.ShipArrivalCommand;
import be.kdg.prog6.waterside.events.ShippingOrderRegisteredEvent;

public interface RegisterShippingOrderUseCase {
    ShippingOrder register(ShipArrivalCommand command);
}
