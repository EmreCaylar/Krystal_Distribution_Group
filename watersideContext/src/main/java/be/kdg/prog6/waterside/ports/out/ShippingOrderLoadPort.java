package be.kdg.prog6.waterside.ports.out;

import be.kdg.prog6.waterside.domain.ShippingOrder;

import java.util.UUID;

public interface ShippingOrderLoadPort {
    ShippingOrder loadShippingOrderById(UUID shippingOrderId);

    ShippingOrder loadByPurchaseOrderId(UUID purchaseOrderId);
}
