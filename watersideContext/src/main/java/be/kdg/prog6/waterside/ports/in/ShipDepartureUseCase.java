package be.kdg.prog6.waterside.ports.in;

import java.util.UUID;

public interface ShipDepartureUseCase {
    boolean isAllowedToDepart(UUID shippingOrderId);
}
