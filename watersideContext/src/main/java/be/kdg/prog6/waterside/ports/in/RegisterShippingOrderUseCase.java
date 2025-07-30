package be.kdg.prog6.waterside.ports.in;

import be.kdg.prog6.waterside.events.ShipArrivalCommand;
import be.kdg.prog6.waterside.events.ShippingOrderRegisteredEvent;

public interface RegisterShippingOrderUseCase {
    ShippingOrderRegisteredEvent register(ShipArrivalCommand command);
}
