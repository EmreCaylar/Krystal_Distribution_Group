package be.kdg.prog6.invoicing.core;

import be.kdg.prog6.invoicing.adapters.out.db.entity.mapper.InvoiceMapper;
import be.kdg.prog6.invoicing.adapters.out.db.repository.InvoiceRepository;
import be.kdg.prog6.invoicing.domain.Invoice;
import be.kdg.prog6.invoicing.ports.in.FetchInvoiceUseCase;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class FetchInvoiceImpl implements FetchInvoiceUseCase {
    private final InvoiceRepository invoiceRepository;

    public FetchInvoiceImpl(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public Optional<Invoice> fetchInvoiceBySellerId(UUID sellerId) {
        return Optional.of(InvoiceMapper.toDomain(invoiceRepository.findUnpaidInvoiceWithLineItemsAndPurchaseOrders(sellerId)));
    }
}
