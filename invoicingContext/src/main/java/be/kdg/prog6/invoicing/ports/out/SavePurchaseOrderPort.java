package be.kdg.prog6.invoicing.ports.out;

import be.kdg.prog6.invoicing.domain.PurchaseOrderLine;

public interface SavePurchaseOrderPort {
    void savePurchaseOrderLines(PurchaseOrderLine purchaseOrderLine);
}
