package be.kdg.prog6.invoicing.adapters.out.db;

import be.kdg.prog6.invoicing.adapters.out.db.entity.mapper.InvoiceMapper;
import be.kdg.prog6.invoicing.adapters.out.db.repository.InvoiceRepository;
import be.kdg.prog6.invoicing.adapters.out.db.repository.LineItemRepository;
import be.kdg.prog6.invoicing.domain.Invoice;
import be.kdg.prog6.invoicing.ports.out.CreateInvoicePort;
import be.kdg.prog6.invoicing.ports.out.LoadInvoicesPort;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class invoicingDBAdapter implements LoadInvoicesPort, CreateInvoicePort {
    private final InvoiceRepository invoiceRepository;
    private final LineItemRepository lineItemRepository;

    public invoicingDBAdapter(InvoiceRepository invoiceRepository, LineItemRepository lineItemRepository) {
        this.invoiceRepository = invoiceRepository;
        this.lineItemRepository = lineItemRepository;
    }

    @Override
    public Optional<Invoice> loadInvoicesForSeller(UUID sellerId) {
        return Optional.ofNullable(invoiceRepository.findUnpaidInvoiceWithLineItems(sellerId))
                .map(InvoiceMapper::toDomain);
    }


    @Override
    public Invoice saveInvoice(Invoice invoice) {

        invoiceRepository.save(InvoiceMapper.toJPA(invoice));
        return invoice;
    }
}
