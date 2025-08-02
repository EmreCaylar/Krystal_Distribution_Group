package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.ports.in.ShipDepartureUseCase;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ShipDepartureImpl implements ShipDepartureUseCase {
    private final ShippingOrderLoadPort shippingOrderLoadPort;

    public ShipDepartureImpl(ShippingOrderLoadPort shippingOrderLoadPort) {
        this.shippingOrderLoadPort = shippingOrderLoadPort;
    }

    @Override
    public boolean isAllowedToDepart(UUID shippingOrderId) {
        ShippingOrder shippingOrder = shippingOrderLoadPort.loadShippingOrderById(shippingOrderId);

        return shippingOrder.isAllowedToDeport();
    }
}
