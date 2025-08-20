package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.PurchaseOrder;
import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.ports.in.GetOrderUseCase;
import be.kdg.prog6.waterside.ports.out.PurchaseOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class GetOrderImpl implements GetOrderUseCase {
    private final PurchaseOrderLoadPort purchaseOrderLoadPort;
    private final ShippingOrderLoadPort shippingOrderLoadPort;

    public GetOrderImpl(PurchaseOrderLoadPort purchaseOrderLoadPort, ShippingOrderLoadPort shippingOrderLoadPort) {
        this.purchaseOrderLoadPort = purchaseOrderLoadPort;
        this.shippingOrderLoadPort = shippingOrderLoadPort;
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrdersOfDate(LocalDate date) {
        return purchaseOrderLoadPort.loadAllPurchaseOrderOnDate(date);
    }

    @Override
    public List<ShippingOrder> getAllShippingOrdersOfDate(LocalDate date) {
        return shippingOrderLoadPort.loadAllShippingOrderOnDate(date);
    }

    @Override
    public ShippingOrder getShippingOrderOfPurchaseOrder(UUID purchaseOrder) {
        return shippingOrderLoadPort.loadByPurchaseOrderId(purchaseOrderLoadPort.loadPurchaseOrderById(purchaseOrder));
    }
}
