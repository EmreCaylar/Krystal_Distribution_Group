package be.kdg.prog6.waterside.ports.out;

import be.kdg.prog6.waterside.domain.PurchaseOrder;
import be.kdg.prog6.waterside.domain.ShippingOrder;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface ShippingOrderLoadPort {
    ShippingOrder loadShippingOrderById(UUID shippingOrderId);

    ShippingOrder loadByPurchaseOrderId(PurchaseOrder purchaseOrder);

    List<ShippingOrder> loadAllShippingOrderOnDate(LocalDate date);

}
