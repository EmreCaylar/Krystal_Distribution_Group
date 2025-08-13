package be.kdg.prog6.invoicing.core;

import be.kdg.prog6.invoicing.events.dto.WarehouseActivityDto;
import be.kdg.prog6.invoicing.domain.Invoice;
import be.kdg.prog6.invoicing.domain.LineItem;
import be.kdg.prog6.invoicing.events.SellerWarehousesEvent;
import be.kdg.prog6.invoicing.events.dto.WarehouseDto;
import be.kdg.prog6.invoicing.ports.in.CalculateDailyAmountUseCase;
import be.kdg.prog6.invoicing.ports.out.CreateInvoicePort;
import be.kdg.prog6.invoicing.ports.out.LoadInvoicesPort;
import be.kdg.prog6.invoicing.ports.out.SellerRequestPublisherPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class CalculateDailyAmountImpl implements CalculateDailyAmountUseCase {
    private static final Logger log = LoggerFactory.getLogger(CalculateDailyAmountImpl.class);

    private final SellerRequestPublisherPort sellerRequestPublisherPort;
    private final CreateInvoicePort createInvoicePort;
    private final LoadInvoicesPort loadInvoicesPort;

    public CalculateDailyAmountImpl(SellerRequestPublisherPort sellerRequestPublisherPort, CreateInvoicePort createInvoicePort, LoadInvoicesPort loadInvoicesPort) {
        this.sellerRequestPublisherPort = sellerRequestPublisherPort;
        this.createInvoicePort = createInvoicePort;
        this.loadInvoicesPort = loadInvoicesPort;
    }

    @Override
    public void calculateDailyAmount() {
        sellerRequestPublisherPort.publishSellerRequest();
    }

    @Override
    public void processReceivedData(SellerWarehousesEvent eventBody) {
        Map<UUID, Map<UUID, WarehouseDto>> sellerWarehouses = eventBody.getSellerWarehouses();
        if (sellerWarehouses == null) {
            log.warn("Seller warehouses map is null!");
            return;
        }

        sellerWarehouses.forEach((sellerId, warehouses) -> {
            // Load existing invoice or create new one
            Invoice invoice = loadInvoicesPort.loadInvoicesForSeller(sellerId)
                    .orElseGet(() -> new Invoice(LocalDate.now(), sellerId));

            log.info("Processing seller: {}, invoice: {}", sellerId, invoice);

            warehouses.forEach((warehouseId, warehouseDto) -> {
                log.info("Warehouse {}, material: {}, cost per day {}, activities {}",
                        warehouseId, warehouseDto.getMaterial(),
                        warehouseDto.getPricePerTon(),
                        warehouseDto.getActivities());

                // Filter yesterday's activities
                List<WarehouseActivityDto> yesterdaysActivities = warehouseDto.getActivities().stream()
                        .filter(a -> a.getDateTime().toLocalDate().isEqual(LocalDate.now().minusDays(1)))
                        .toList();

                if (yesterdaysActivities.isEmpty()) {
                    log.warn("no activities yesterday");
                    return;
                }

                for (WarehouseActivityDto activity : yesterdaysActivities) {
                    if ("SAVED".equalsIgnoreCase(activity.getAction())) {
                        // Add new line item starting yesterday
                        LineItem li = new LineItem(
                                warehouseDto.getMaterial(),
                                activity.getAmount(),
                                activity.getDateTime(),
                                warehouseDto.getPricePerTon()
                        );
                        invoice.addLineItem(li);
                        log.info("Added SAVED line item: {} tons of {}", activity.getAmount(), warehouseDto.getMaterial());

                    } else if ("SOLD".equalsIgnoreCase(activity.getAction())) {
                        double remainingToSell = activity.getAmount();

                        // Get open (no endDate) items for same material, oldest first
                        List<LineItem> openItems = invoice.getLineItems().stream()
                                .filter(li -> li.getEndDate() == null &&
                                        li.getMaterialName().equalsIgnoreCase(warehouseDto.getMaterial()))
                                .sorted(Comparator.comparing(LineItem::getDateOfArrival))
                                .toList();

                        for (LineItem openItem : openItems) {
                            if (remainingToSell <= 0) break;

                            double openAmount = openItem.getAmountInTons();
                            while (remainingToSell != 0) {
                                if (openAmount <= remainingToSell) {
                                    // Fully sell this item → close it
                                    openItem.closeLine(activity.getDateTime().toLocalDate());
                                    remainingToSell -= openAmount;
                                    log.info("Closed full line item: {} tons of {}", openAmount, warehouseDto.getMaterial());
                                } else {
                                    // Partial sale → split into closed part + remaining part
                                    double soldPart = remainingToSell;
                                    double leftover = openAmount - soldPart;

                                    openItem.closeLine(activity.getDateTime().toLocalDate());

                                    // Closed sold part
                                    LineItem newLine = new LineItem(
                                            openItem.getMaterialName(),
                                            leftover,
                                            activity.getDateTime(),
                                            warehouseDto.getPricePerTon()
                                    );
                                    invoice.addLineItem(newLine);

                                    log.info("Partially sold {} tons of {}, leftover {} tons still accruing",
                                            soldPart, warehouseDto.getMaterial(), leftover);

                                    remainingToSell = leftover;
                                }
                            }
                        }

                        if (remainingToSell > 0) {
                            log.warn("Sold {} tons of {} but only partially matched to open items",
                                    remainingToSell, warehouseDto.getMaterial());
                        }
                    }
                }

            });
            log.error("invoice: {}", invoice);
            // Persist updated invoice
            createInvoicePort.saveInvoice(invoice);
        });
    }

}
