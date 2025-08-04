package be.kdg.prog6.waterside.ports.out;

import be.kdg.prog6.waterside.domain.PurchaseOrder;

import java.util.UUID;

public interface PurchaseOrderSavePort {
    PurchaseOrder savePurchaseOrder(PurchaseOrder purchaseOrder);

    void updatePurchaseOrder(PurchaseOrder purchaseOrder);

    void deletePurchaseOrder(UUID purchaseOrderId);
}
