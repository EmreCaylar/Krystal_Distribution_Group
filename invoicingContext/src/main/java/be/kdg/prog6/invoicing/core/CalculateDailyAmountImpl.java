package be.kdg.prog6.invoicing.core;

import be.kdg.prog6.invoicing.events.dto.WarehouseActivityDto;
import be.kdg.prog6.invoicing.domain.Invoice;
import be.kdg.prog6.invoicing.domain.LineItem;
import be.kdg.prog6.invoicing.events.SellerWarehousesEvent;
import be.kdg.prog6.invoicing.events.dto.WarehouseDto;
import be.kdg.prog6.invoicing.ports.in.CalculateDailyAmountUseCase;
import be.kdg.prog6.invoicing.ports.out.SaveInvoicePort;
import be.kdg.prog6.invoicing.ports.out.LoadInvoicesPort;
import be.kdg.prog6.invoicing.ports.out.PublisherSellerRequestPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class CalculateDailyAmountImpl implements CalculateDailyAmountUseCase {
    private static final Logger log = LoggerFactory.getLogger(CalculateDailyAmountImpl.class);

    private final PublisherSellerRequestPort sellerRequestPublisherPort;
    private final SaveInvoicePort createInvoicePort;
    private final LoadInvoicesPort loadInvoicesPort;

    public CalculateDailyAmountImpl(PublisherSellerRequestPort sellerRequestPublisherPort, SaveInvoicePort createInvoicePort, LoadInvoicesPort loadInvoicesPort) {
        this.sellerRequestPublisherPort = sellerRequestPublisherPort;
        this.createInvoicePort = createInvoicePort;
        this.loadInvoicesPort = loadInvoicesPort;
    }

    @Override
    @Scheduled(cron = "0 0 8 * * *")
    public void calculateDailyAmount() {
        log.warn("Calculating daily amount for all sellers, requesting warehouse data...");
        sellerRequestPublisherPort.publishSellerRequest();
    }

    @Override
    public void processReceivedData(SellerWarehousesEvent event) {
        if (event.getSellerWarehouses() == null) {
            log.warn("Seller warehouses map is null!");
            return;
        }

        event.getSellerWarehouses().forEach((sellerId, warehouses) -> {
            Invoice invoice = loadInvoicesPort.loadInvoicesForSeller(sellerId)
                    .orElseGet(() -> new Invoice(LocalDate.now(), sellerId));

            warehouses.values().forEach(warehouse -> {
                List<WarehouseActivityDto> activities = getRelevantActivities(sellerId, warehouse);

                if (activities.isEmpty()) {
                    log.warn("No relevant activities for seller {} in warehouse {}", sellerId, warehouse.getMaterial());
                    return;
                }

                activities.forEach(activity -> processActivity(invoice, warehouse, activity));
            });

            log.info("Processed invoice for seller {}: total={}", sellerId, invoice.calculateTotal());
            createInvoicePort.saveInvoice(invoice);
        });
    }
    private List<WarehouseActivityDto> getRelevantActivities(UUID sellerId, WarehouseDto warehouse) {
        boolean hasPaidInvoices = !loadInvoicesPort.loadAllPaidInvoices(sellerId).isEmpty();
        LocalDate yesterday = LocalDate.now().minusDays(1);

        return warehouse.getActivities().stream()
                .filter(a -> !hasPaidInvoices || a.getDateTime().toLocalDate().isEqual(yesterday))
                .toList();
    }
    private void processActivity(Invoice invoice, WarehouseDto warehouse, WarehouseActivityDto activity) {
        switch (activity.getAction().toUpperCase()) {
            case "SAVED" -> invoice.addMaterial(
                    warehouse.getMaterial(),
                    activity.getAmount(),
                    activity.getDateTime(),
                    warehouse.getPricePerTon()
            );
            case "SOLD" -> invoice.sellMaterial(
                    warehouse.getMaterial(),
                    activity.getAmount(),
                    activity.getDateTime(),
                    warehouse.getPricePerTon()
            );
            default -> log.warn("Unknown action: {}", activity.getAction());
        }
    }


}
