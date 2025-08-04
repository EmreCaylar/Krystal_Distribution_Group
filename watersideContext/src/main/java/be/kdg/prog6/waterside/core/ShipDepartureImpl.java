package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.ports.in.ShipDepartureUseCase;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderSavePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ShipDepartureImpl implements ShipDepartureUseCase {
    private static final Logger log = LoggerFactory.getLogger(ShipDepartureImpl.class);
    private final ShippingOrderLoadPort shippingOrderLoadPort;
    private final ShippingOrderSavePort shippingOrderSavePort;

    public ShipDepartureImpl(ShippingOrderLoadPort shippingOrderLoadPort, ShippingOrderSavePort shippingOrderSavePort) {
        this.shippingOrderLoadPort = shippingOrderLoadPort;
        this.shippingOrderSavePort = shippingOrderSavePort;
    }

    @Override
    public boolean isAllowedToDepart(UUID shippingOrderId) {
        ShippingOrder shippingOrder = shippingOrderLoadPort.loadShippingOrderById(shippingOrderId);
        if (shippingOrder.isAllowedToDeport()){
            shippingOrder.departure();
            shippingOrderSavePort.saveShippingOrder(shippingOrder);
            return true;
        } else {
            log.warn("Ship is not allowed to leave: {}. shipping order: {}",
                    shippingOrderId, shippingOrder);
            return false;
        }
    }
}
