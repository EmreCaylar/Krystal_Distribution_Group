package be.kdg.prog6.invoicing.ports.out;

import be.kdg.prog6.invoicing.domain.PurchaseOrderLine;

import java.util.List;
import java.util.UUID;

public interface LoadPurchaseOrderLinesPort {
    List<PurchaseOrderLine> loadByInvoice(UUID invoiceId);
}
