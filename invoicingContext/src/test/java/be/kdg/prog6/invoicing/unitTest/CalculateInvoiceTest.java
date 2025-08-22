package be.kdg.prog6.invoicing.unitTest;

import be.kdg.prog6.invoicing.core.CalculateDailyAmountImpl;
import be.kdg.prog6.invoicing.events.SellerWarehousesEvent;
import be.kdg.prog6.invoicing.events.dto.WarehouseActivityDto;
import be.kdg.prog6.invoicing.events.dto.WarehouseDto;
import be.kdg.prog6.invoicing.ports.out.SaveInvoicePort;
import be.kdg.prog6.invoicing.ports.out.LoadInvoicesPort;
import org.junit.jupiter.api.BeforeEach;

import be.kdg.prog6.invoicing.domain.Invoice;
import be.kdg.prog6.invoicing.domain.LineItem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
public class CalculateInvoiceTest {

    @InjectMocks
    private CalculateDailyAmountImpl calculateDailyAmount;

    @Mock
    private SaveInvoicePort createInvoicePort;
    @Mock
    private LoadInvoicesPort loadInvoicesPort;

    private UUID sellerId;
    private UUID warehouseId;

    @BeforeEach
    void setUp() {
        sellerId = UUID.randomUUID();
        warehouseId = UUID.randomUUID();
    }

    private WarehouseActivityDto createActivity(String action, double amount, LocalDateTime dateTime) {
        WarehouseActivityDto activity = new WarehouseActivityDto();
        activity.setAction(action);
        activity.setAmount(amount);
        activity.setDateTime(dateTime);
        return activity;
    }

    private WarehouseDto createWarehouse(String material, int pricePerTon, List<WarehouseActivityDto> activities) {
        WarehouseDto warehouse = new WarehouseDto();
        warehouse.setMaterial(material);
        warehouse.setPricePerTon(pricePerTon);
        warehouse.setActivities(activities);
        return warehouse;
    }

    private Map<UUID, Map<UUID, WarehouseDto>> wrapWarehouseMap(WarehouseDto warehouse) {
        return Map.of(sellerId, Map.of(warehouseId, warehouse));
    }

    private Invoice createExistingInvoiceWithLineItems(LineItem... items) {
        Invoice invoice = new Invoice(LocalDate.now(), sellerId);
        Arrays.stream(items).forEach(invoice::addLineItem);
        return invoice;
    }

    @Test
    void savedOnlyAddsLineItem() {
        WarehouseActivityDto activity = createActivity("SAVED", 50, LocalDateTime.now().minusDays(1));
        WarehouseDto warehouse = createWarehouse("CEMENT", 1, List.of(activity));

        when(loadInvoicesPort.loadInvoicesForSeller(sellerId)).thenReturn(Optional.empty());

        calculateDailyAmount.processReceivedData(new SellerWarehousesEvent(wrapWarehouseMap(warehouse)));

        ArgumentCaptor<Invoice> captor = ArgumentCaptor.forClass(Invoice.class);
        verify(createInvoicePort).saveInvoice(captor.capture());

        Invoice invoice = captor.getValue();
        assertEquals(1, invoice.getLineItems().size());

        LineItem li = invoice.getLineItems().iterator().next();
        assertEquals("CEMENT", li.getMaterialName());
        assertEquals(1, li.getDaysOfStorage());
        assertEquals(50, li.getAmountInTons());
        assertNull(li.getEndDate());
        assertEquals(0, invoice.calculateTotal().compareTo(new BigDecimal(50)), "Total charge should match");
    }

    @Test
    void existingInvoiceAddsMultipleLineItems() {
        LineItem li1 = new LineItem("CEMENT", 50, LocalDateTime.now().minusDays(3), 1);
        LineItem li2 = new LineItem("CEMENT", 50, LocalDateTime.now().minusDays(2), 1);
        Invoice existingInvoice = createExistingInvoiceWithLineItems(li1, li2);

        WarehouseDto warehouse = createWarehouse("CEMENT", 1, Collections.emptyList());
        when(loadInvoicesPort.loadInvoicesForSeller(sellerId)).thenReturn(Optional.of(existingInvoice));

        calculateDailyAmount.processReceivedData(new SellerWarehousesEvent(wrapWarehouseMap(warehouse)));

        ArgumentCaptor<Invoice> captor = ArgumentCaptor.forClass(Invoice.class);
        verify(createInvoicePort).saveInvoice(captor.capture());

        Invoice invoice = captor.getValue();
        assertEquals(2, invoice.getLineItems().size());

        BigDecimal expectedTotal = BigDecimal.valueOf(50*3*1 + 50*2*1);
        assertEquals(0, invoice.calculateTotal().compareTo(expectedTotal), "Total charge should match expected");
    }

    @Test
    void noActivitiesDoesNotChangeInvoice() {
        LineItem li1 = new LineItem("CEMENT", 50, LocalDateTime.now().minusDays(3), 20);
        LineItem li2 = new LineItem("CEMENT", 30, LocalDateTime.now().minusDays(2), 20);
        Invoice existingInvoice = createExistingInvoiceWithLineItems(li1, li2);

        WarehouseDto warehouse = createWarehouse("CEMENT", 20, Collections.emptyList());
        when(loadInvoicesPort.loadInvoicesForSeller(sellerId)).thenReturn(Optional.of(existingInvoice));

        calculateDailyAmount.processReceivedData(new SellerWarehousesEvent(wrapWarehouseMap(warehouse)));

        ArgumentCaptor<Invoice> captor = ArgumentCaptor.forClass(Invoice.class);
        verify(createInvoicePort).saveInvoice(captor.capture());
        Invoice invoice = captor.getValue();

        assertEquals(2, invoice.getLineItems().size());
        BigDecimal expectedTotal = BigDecimal.valueOf(50*3*20 + 30*2*20);
        assertEquals(0, invoice.calculateTotal().compareTo(expectedTotal));
    }

    @Test
    void soldPartiallyReducesOldestLineItem() {
        LineItem old1 = new LineItem("CEMENT", 50, LocalDateTime.now().minusDays(3), 10);
        LineItem old2 = new LineItem("CEMENT", 5, LocalDateTime.now().minusDays(2), 10);
        Invoice existingInvoice = createExistingInvoiceWithLineItems(old1, old2);

        WarehouseActivityDto sold = createActivity("SOLD", 52, LocalDateTime.now().minusDays(1));
        WarehouseDto warehouse = createWarehouse("CEMENT", 10, List.of(sold));

        when(loadInvoicesPort.loadInvoicesForSeller(sellerId)).thenReturn(Optional.of(existingInvoice));

        calculateDailyAmount.processReceivedData(new SellerWarehousesEvent(wrapWarehouseMap(warehouse)));

        ArgumentCaptor<Invoice> captor = ArgumentCaptor.forClass(Invoice.class);
        verify(createInvoicePort).saveInvoice(captor.capture());
        Invoice invoice = captor.getValue();

        assertEquals(3, invoice.getLineItems().size(), "One new line item for leftover should be added");

        // First line closed
        assertEquals(LocalDate.now().minusDays(1), old1.getEndDate());

        assertEquals(0, invoice.calculateTotal().compareTo(new BigDecimal(1630)));
    }
}
