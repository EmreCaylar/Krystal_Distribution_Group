package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.ports.in.ShowOrderStatusUseCase;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ShowOrderStatusImpl implements ShowOrderStatusUseCase {
    private final ShippingOrderLoadPort shippingOrderLoadPort;

    public ShowOrderStatusImpl(ShippingOrderLoadPort shippingOrderLoadPort) {
        this.shippingOrderLoadPort = shippingOrderLoadPort;
    }

    @Override
    public ShippingOrder getShippingOrder(UUID orderId) {
        return shippingOrderLoadPort.loadShippingOrderById(orderId);
    }
}
