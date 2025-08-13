package be.kdg.prog6.invoicing.ports.out;

import be.kdg.prog6.invoicing.domain.Invoice;

public interface CreateInvoicePort {
    Invoice saveInvoice(Invoice invoice);
}
