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
            Optional<Invoice> optionalInvoice = loadInvoicesPort.loadInvoicesForSeller(sellerId);
            Invoice invoice;
            if (optionalInvoice.isPresent()) {
                invoice = optionalInvoice.get();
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

                            while (remainingToSell != 0) {
                                for (LineItem openItem : openItems) {
                                    if (remainingToSell <= 0) break;

                                    double amountRemainingInStorage = openItem.getAmountInTons();
                                    if (amountRemainingInStorage <= remainingToSell) {
                                        // Fully sell this item → close it
                                        openItem.closeLine(activity.getDateTime().toLocalDate());
                                        remainingToSell -= amountRemainingInStorage;
                                        log.info("Closed full line item: {} tons of {}", amountRemainingInStorage, warehouseDto.getMaterial());
                                    } else {
                                        double leftover = amountRemainingInStorage - remainingToSell;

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
                                                remainingToSell, warehouseDto.getMaterial(), leftover);

                                        remainingToSell = 0;
                                    }
                                }
                            }
                        }
                    }
                });

            }else {
                log.warn("No invoice was found, creating one...");
                // No existing invoice → create new one
                invoice = new Invoice(LocalDate.now(), sellerId);
                log.info("Created new invoice for seller: {}", sellerId);

                warehouses.forEach((warehouseId, warehouseDto) -> {
                    log.info("Warehouse {}, material: {}, cost per day {}, activities {}",
                            warehouseId, warehouseDto.getMaterial(),
                            warehouseDto.getPricePerTon(),
                            warehouseDto.getActivities());

                    for (WarehouseActivityDto activity : warehouseDto.getActivities()) {  // process all activities
                        if ("SAVED".equalsIgnoreCase(activity.getAction())) {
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

                            // Get open items (will be empty if this is first invoice)
                            List<LineItem> openItems = invoice.getLineItems().stream()
                                    .filter(li -> li.getEndDate() == null &&
                                            li.getMaterialName().equalsIgnoreCase(warehouseDto.getMaterial()))
                                    .sorted(Comparator.comparing(LineItem::getDateOfArrival))
                                    .toList();

                            if (openItems.isEmpty()) {
                                log.warn("Sold {} tons of {} but no open inventory exists yet", remainingToSell, warehouseDto.getMaterial());
                                // Optional: could create negative lines or skip
                                continue;
                            }

                            while (remainingToSell != 0) {
                                for (LineItem openItem : openItems) {
                                    if (remainingToSell <= 0) break;

                                    double amountRemainingInStorage = openItem.getAmountInTons();
                                    if (amountRemainingInStorage <= remainingToSell) {
                                        openItem.closeLine(activity.getDateTime().toLocalDate());
                                        remainingToSell -= amountRemainingInStorage;
                                        log.info("Closed full line item: {} tons of {}", amountRemainingInStorage, warehouseDto.getMaterial());
                                    } else {
                                        double leftover = amountRemainingInStorage - remainingToSell;
                                        openItem.closeLine(activity.getDateTime().toLocalDate());

                                        LineItem newLine = new LineItem(
                                                openItem.getMaterialName(),
                                                leftover,
                                                activity.getDateTime(),
                                                warehouseDto.getPricePerTon()
                                        );
                                        invoice.addLineItem(newLine);

                                        log.info("Partially sold {} tons of {}, leftover {} tons still accruing",
                                                remainingToSell, warehouseDto.getMaterial(), leftover);

                                        remainingToSell = 0;
                                    }
                                }
                            }
                        }
                    }
                });
            }
            log.error("invoice: {}, total: {}", invoice, invoice.calculateTotal());
            // Persist updated invoice
            createInvoicePort.saveInvoice(invoice);
        });
    }

}
