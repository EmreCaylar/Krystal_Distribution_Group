package be.kdg.prog6.invoicing.unitTest;

import be.kdg.prog6.invoicing.core.CalculateDailyAmountImpl;
import be.kdg.prog6.invoicing.events.SellerWarehousesEvent;
import be.kdg.prog6.invoicing.events.dto.WarehouseActivityDto;
import be.kdg.prog6.invoicing.events.dto.WarehouseDto;
import be.kdg.prog6.invoicing.ports.out.CreateInvoicePort;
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
    private static final Logger log = LoggerFactory.getLogger(CalculateInvoiceTest.class);

    @InjectMocks
    private CalculateDailyAmountImpl calculateDailyAmount;
    @Mock
    private CreateInvoicePort createInvoicePort;
    @Mock
    private LoadInvoicesPort loadInvoicesPort;

    @BeforeEach
    void setUp() {
        createInvoicePort = mock(CreateInvoicePort.class);
        loadInvoicesPort = mock(LoadInvoicesPort.class);

        calculateDailyAmount = new CalculateDailyAmountImpl(null, createInvoicePort, loadInvoicesPort);
    }

    @Test
    void testSavedOnlyAddsLineItem() {
        UUID sellerId = UUID.randomUUID();
        UUID warehouseId = UUID.randomUUID();
        int daysOfStorage = 1;
        int amount = 50;
        int price = 1;

        WarehouseActivityDto savedActivity = new WarehouseActivityDto();
        savedActivity.setAction("SAVED");
        savedActivity.setAmount(amount);
        savedActivity.setDateTime(LocalDateTime.now().minusDays(daysOfStorage));

        WarehouseDto warehouseDto = new WarehouseDto();
        warehouseDto.setMaterial("CEMENT");
        warehouseDto.setPricePerTon(price);
        warehouseDto.setActivities(Collections.singletonList(savedActivity));

        Map<UUID, WarehouseDto> warehouses = Map.of(warehouseId, warehouseDto);
        Map<UUID, Map<UUID, WarehouseDto>> sellerWarehouses = Map.of(sellerId, warehouses);

        when(loadInvoicesPort.loadInvoicesForSeller(sellerId)).thenReturn(Optional.empty());

        calculateDailyAmount.processReceivedData(new SellerWarehousesEvent(sellerWarehouses));

        ArgumentCaptor<Invoice> captor = ArgumentCaptor.forClass(Invoice.class);
        verify(createInvoicePort).saveInvoice(captor.capture());

        Invoice invoice = captor.getValue();
        assertEquals(1, invoice.getLineItems().size());

        LineItem li = invoice.getLineItems().get(0);
        assertEquals("CEMENT", li.getMaterialName());
        assertEquals(daysOfStorage, li.getDaysOfStorage());
        assertEquals(50, li.getAmountInTons());
        assertNull(li.getEndDate());

        assertEquals(0, invoice.calculateTotal().compareTo(new BigDecimal(amount * daysOfStorage * price)), "Total charge should match expected");
    }

    @Test
    void testSavedOnlyAddsLineItem_FromThreeDaysAgo() {
        UUID sellerId = UUID.randomUUID();
        UUID warehouseId = UUID.randomUUID();
        int daysOfStorage = 3;
        int amount = 50;
        int price = 1;

        LineItem oldLineItem = new LineItem("CEMENT", amount, LocalDateTime.now().minusDays(daysOfStorage), price);
        LineItem oldLineItem2 = new LineItem("CEMENT", amount, LocalDateTime.now().minusDays(daysOfStorage-1), price);

        Invoice existingInvoice = new Invoice(LocalDate.now(), sellerId);
        existingInvoice.addLineItem(oldLineItem);
        existingInvoice.addLineItem(oldLineItem2);

        WarehouseDto warehouseDto = new WarehouseDto();
        warehouseDto.setActivities(Collections.emptyList());

        Map<UUID, WarehouseDto> warehouses = Map.of(warehouseId, warehouseDto);
        Map<UUID, Map<UUID, WarehouseDto>> sellerWarehouses = Map.of(sellerId, warehouses);

        when(loadInvoicesPort.loadInvoicesForSeller(sellerId)).thenReturn(Optional.of(existingInvoice));

        calculateDailyAmount.processReceivedData(new SellerWarehousesEvent(sellerWarehouses));

        ArgumentCaptor<Invoice> captor = ArgumentCaptor.forClass(Invoice.class);
        verify(createInvoicePort).saveInvoice(captor.capture());

        Invoice invoice = captor.getValue();
        assertEquals(2, invoice.getLineItems().size());

        LineItem li = invoice.getLineItems().get(0);
        assertEquals("CEMENT", li.getMaterialName());
        assertEquals(daysOfStorage, li.getDaysOfStorage());
        assertEquals(amount*2, invoice.getLineItems().stream()
                .mapToDouble(LineItem::getAmountInTons)
                .sum());
        assertNull(li.getEndDate());

        BigDecimal expectedTotal = (BigDecimal.valueOf(amount)
                .multiply(BigDecimal.valueOf(daysOfStorage))
                .multiply(BigDecimal.valueOf(price))).add((BigDecimal.valueOf(amount)
                .multiply(BigDecimal.valueOf(daysOfStorage-1))
                .multiply(BigDecimal.valueOf(price))));

        assertEquals(0, invoice.calculateTotal().compareTo(expectedTotal),
                "Total charge should match expected");
    }


    @Test
    void testNoActivitiesDoesNothing() {
        UUID sellerId = UUID.randomUUID();
        UUID warehouseId = UUID.randomUUID();
        int price = 20;
        int amount1 = 50;
        int amount2 = 30;


        // Previous loads
        LineItem oldLineItem1 = new LineItem("CEMENT", amount1, LocalDateTime.now().minusDays(3), price);
        LineItem oldLineItem2 = new LineItem("CEMENT", amount2, LocalDateTime.now().minusDays(2),price);

        Invoice existingInvoice = new Invoice(LocalDate.now(), sellerId);
        existingInvoice.addLineItem(oldLineItem1);
        existingInvoice.addLineItem(oldLineItem2);

        WarehouseDto warehouseDto = new WarehouseDto();
        warehouseDto.setMaterial("CEMENT");
        warehouseDto.setPricePerTon(price);
        warehouseDto.setActivities(Collections.emptyList());

        Map<UUID, WarehouseDto> warehouses = Map.of(warehouseId, warehouseDto);
        Map<UUID, Map<UUID, WarehouseDto>> sellerWarehouses = Map.of(sellerId, warehouses);

        // Return the existing invoice with previous loads
        when(loadInvoicesPort.loadInvoicesForSeller(sellerId)).thenReturn(Optional.of(existingInvoice));

        calculateDailyAmount.processReceivedData(new SellerWarehousesEvent(sellerWarehouses));

        ArgumentCaptor<Invoice> captor = ArgumentCaptor.forClass(Invoice.class);
        verify(createInvoicePort).saveInvoice(captor.capture());
        Invoice invoice = captor.getValue();

        // The existing line items remain
        assertEquals(2, invoice.getLineItems().size());
        BigDecimal expectedTotal = (BigDecimal.valueOf(amount1)
                .multiply(BigDecimal.valueOf(3))
                .multiply(BigDecimal.valueOf(price))).add((BigDecimal.valueOf(amount2)
                .multiply(BigDecimal.valueOf(2))
                .multiply(BigDecimal.valueOf(price))));

        assertEquals(0, invoice.calculateTotal().compareTo(expectedTotal),
                "Total charge should match expected");
    }

@Test
    void testPartialSaleFromOldLineItem() {
        UUID sellerId = UUID.randomUUID();
        UUID warehouseId = UUID.randomUUID();
        int price = 10;
        int amount1 = 50;


        // Previous loads
        LineItem oldLineItem1 = new LineItem("CEMENT", amount1, LocalDateTime.now().minusDays(3), price);

        Invoice existingInvoice = new Invoice(LocalDate.now(), sellerId);
        existingInvoice.addLineItem(oldLineItem1);

        WarehouseActivityDto soldActivity = new WarehouseActivityDto();
        soldActivity.setAction("SOLD");
        soldActivity.setAmount(20);
        soldActivity.setDateTime(LocalDateTime.now().minusDays(1));

        WarehouseDto warehouseDto = new WarehouseDto();
        warehouseDto.setMaterial("CEMENT");
        warehouseDto.setPricePerTon(price);
        warehouseDto.setActivities(Collections.singletonList(soldActivity));


        Map<UUID, WarehouseDto> warehouses = Map.of(warehouseId, warehouseDto);
        Map<UUID, Map<UUID, WarehouseDto>> sellerWarehouses = Map.of(sellerId, warehouses);

        // Return the existing invoice with previous loads
        when(loadInvoicesPort.loadInvoicesForSeller(sellerId)).thenReturn(Optional.of(existingInvoice));

        calculateDailyAmount.processReceivedData(new SellerWarehousesEvent(sellerWarehouses));

        ArgumentCaptor<Invoice> captor = ArgumentCaptor.forClass(Invoice.class);
        verify(createInvoicePort).saveInvoice(captor.capture());
        Invoice invoice = captor.getValue();

        // The existing line items remain
        assertEquals(2, invoice.getLineItems().size());
        BigDecimal expectedTotal = (BigDecimal.valueOf(amount1)
                .multiply(BigDecimal.valueOf(3))
                .multiply(BigDecimal.valueOf(price)));

        assertEquals(0, invoice.calculateTotal().compareTo(new BigDecimal(1800)),
                "Total charge should match expected");
    }



    @Test
    void testSoldPartiallyReducesOldestLineItem() {
        UUID sellerId = UUID.randomUUID();
        UUID warehouseId = UUID.randomUUID();

        // Old SAVED items
        LineItem oldLineItem1 = new LineItem("CEMENT", 50, LocalDateTime.now().minusDays(3), 10);
        LineItem oldLineItem2 = new LineItem("CEMENT", 5, LocalDateTime.now().minusDays(2), 10);

        Invoice existingInvoice = new Invoice(LocalDate.now(), sellerId);
        existingInvoice.addLineItem(oldLineItem1);
        existingInvoice.addLineItem(oldLineItem2);

        WarehouseActivityDto soldActivity = new WarehouseActivityDto();
        soldActivity.setAction("SOLD");
        soldActivity.setAmount(52);
        soldActivity.setDateTime(LocalDateTime.now().minusDays(1));

        WarehouseDto warehouseDto = new WarehouseDto();
        warehouseDto.setMaterial("CEMENT");
        warehouseDto.setPricePerTon(10);
        warehouseDto.setActivities(Collections.singletonList(soldActivity));

        Map<UUID, WarehouseDto> warehouses = Map.of(warehouseId, warehouseDto);
        Map<UUID, Map<UUID, WarehouseDto>> sellerWarehouses = Map.of(sellerId, warehouses);

        when(loadInvoicesPort.loadInvoicesForSeller(sellerId)).thenReturn(Optional.of(existingInvoice));

        calculateDailyAmount.processReceivedData(new SellerWarehousesEvent(sellerWarehouses));

        ArgumentCaptor<Invoice> captor = ArgumentCaptor.forClass(Invoice.class);
        verify(createInvoicePort).saveInvoice(captor.capture());

        Invoice invoice = captor.getValue();

        // First line item should be closed
        assertEquals(LocalDate.now().minusDays(1), invoice.getLineItems().get(0).getEndDate());

        // Second line item partially sold, leftover should still accrue
        LineItem secondItem = invoice.getLineItems().get(1);
        assertEquals(3, secondItem.getAmountInTons());

        // Check that new closed line item exists for sold part
        Optional<LineItem> closedPart = invoice.getLineItems().stream()
                .filter(li -> li.getEndDate() != null && li.getAmountInTons() == 50)
                .findFirst();
        assertTrue(closedPart.isPresent());

        // Increment storage days and calculate charge for all line items
        invoice.getLineItems().forEach(li -> li.incrementDaysOfStorage(warehouseDto.getPricePerTon()));
        log.error("invoice: {}",invoice);
        // Check total
        BigDecimal expectedTotal = invoice.calculateTotal();
        assertEquals(new BigDecimal("1070"), expectedTotal, "Total charge should match expected");
    }


}
