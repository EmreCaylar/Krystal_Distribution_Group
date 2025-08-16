package be.kdg.prog6.invoicing.ports.in;

import be.kdg.prog6.invoicing.events.PurchaseOrderInvoiceCommand;

public interface CalculatePOChargeUseCase {
    void addNewPo(PurchaseOrderInvoiceCommand poCommand);
}
