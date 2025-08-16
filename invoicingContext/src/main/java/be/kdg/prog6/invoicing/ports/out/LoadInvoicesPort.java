package be.kdg.prog6.invoicing.ports.out;

import be.kdg.prog6.invoicing.domain.Invoice;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoadInvoicesPort {
    Optional<Invoice> loadInvoicesForSeller(UUID sellerId);
    List<Invoice> loadAllPaidInvoices(UUID sellerId);
}
