package be.kdg.prog6.waterside.ports.out;

import be.kdg.prog6.waterside.events.PurchaseOrderInvoiceCommand;

public interface PublishPurchaseOrderPort {
    void publishPurchaseOrderInvoiceCommand(PurchaseOrderInvoiceCommand purchaseOrderInvoiceCommand);
}
