package be.kdg.prog6.invoicing.ports.in;

import be.kdg.prog6.invoicing.domain.Invoice;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FetchInvoiceUseCase {
    Optional<Invoice> fetchInvoiceBySellerId(UUID sellerId);
}
