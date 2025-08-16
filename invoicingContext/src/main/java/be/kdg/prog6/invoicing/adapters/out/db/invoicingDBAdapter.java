package be.kdg.prog6.invoicing.adapters.out.db;

import be.kdg.prog6.invoicing.adapters.out.db.entity.mapper.InvoiceMapper;
import be.kdg.prog6.invoicing.adapters.out.db.repository.InvoiceRepository;
import be.kdg.prog6.invoicing.adapters.out.db.repository.LineItemRepository;
import be.kdg.prog6.invoicing.domain.Invoice;
import be.kdg.prog6.invoicing.ports.out.SaveInvoicePort;
import be.kdg.prog6.invoicing.ports.out.LoadInvoicesPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class invoicingDBAdapter implements LoadInvoicesPort, SaveInvoicePort {
    private final InvoiceRepository invoiceRepository;
    private final LineItemRepository lineItemRepository;

    public invoicingDBAdapter(InvoiceRepository invoiceRepository, LineItemRepository lineItemRepository) {
        this.invoiceRepository = invoiceRepository;
        this.lineItemRepository = lineItemRepository;
    }

    @Override
    public Optional<Invoice> loadInvoicesForSeller(UUID sellerId) {
        return Optional.ofNullable(invoiceRepository.findUnpaidInvoiceWithLineItemsAndPurchaseOrders(sellerId))
                .map(InvoiceMapper::toDomain);
    }

    @Override
    public List<Invoice> loadAllPaidInvoices(UUID sellerId) {
        return invoiceRepository.findAllPaidInvoices(sellerId)
                .stream()
                .map(InvoiceMapper::toDomain)
                .toList();
    }


    @Override
    public Invoice saveInvoice(Invoice invoice) {

        invoiceRepository.save(InvoiceMapper.toJPA(invoice));
        return invoice;
    }
}
