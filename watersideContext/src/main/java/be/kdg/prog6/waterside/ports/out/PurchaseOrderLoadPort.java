package be.kdg.prog6.waterside.ports.out;

import be.kdg.prog6.waterside.domain.PurchaseOrder;

import java.util.UUID;

public interface PurchaseOrderLoadPort {
    PurchaseOrder loadPurchaseOrderById(UUID purchaseOrderId);
}
