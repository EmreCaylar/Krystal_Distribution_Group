package be.kdg.prog6.invoicing.core;

import be.kdg.prog6.invoicing.domain.Invoice;
import be.kdg.prog6.invoicing.domain.PurchaseOrderLine;
import be.kdg.prog6.invoicing.events.PurchaseOrderInvoiceCommand;
import be.kdg.prog6.invoicing.ports.in.CalculatePOChargeUseCase;
import be.kdg.prog6.invoicing.ports.out.LoadInvoicesPort;
import be.kdg.prog6.invoicing.ports.out.LoadPurchaseOrderLinesPort;
import be.kdg.prog6.invoicing.ports.out.SaveInvoicePort;
import be.kdg.prog6.invoicing.ports.out.SavePurchaseOrderPort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class CalculatePOChargeImpl implements CalculatePOChargeUseCase {
    private final LoadInvoicesPort loadInvoicesPort;
    private final SaveInvoicePort saveInvoicePort;

    public CalculatePOChargeImpl(LoadInvoicesPort loadInvoicesPort, SaveInvoicePort saveInvoicePort) {
        this.loadInvoicesPort = loadInvoicesPort;
        this.saveInvoicePort = saveInvoicePort;
    }

    @Override
    public void addNewPo(PurchaseOrderInvoiceCommand poCommand) {
        Invoice invoice = loadInvoicesPort.loadInvoicesForSeller(poCommand.getSellerId()).orElse(new Invoice(LocalDate.now(), poCommand.getSellerId()));
        invoice.addPurchaseOrderLine(new PurchaseOrderLine(UUID.randomUUID(),
                poCommand.getSellerId(),
                poCommand.getBuyer(),
                poCommand.getTotalPrice(),
                poCommand.getDate(),
                poCommand.getPurchaseId()));
        saveInvoicePort.saveInvoice(invoice);
    }
}
