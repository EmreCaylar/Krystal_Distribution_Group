package be.kdg.prog6.waterside.ports.in;

import be.kdg.prog6.waterside.domain.PurchaseOrder;
import be.kdg.prog6.waterside.events.CreatePurchaseOrderCommand;

public interface CreatePurchaseOrderUseCase {
    PurchaseOrder createPurchaseOrder(CreatePurchaseOrderCommand purchaseOrder);
}