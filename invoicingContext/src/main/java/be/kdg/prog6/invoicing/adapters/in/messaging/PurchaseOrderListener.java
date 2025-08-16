package be.kdg.prog6.invoicing.adapters.in.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.invoicing.adapters.in.EventHandler;
import be.kdg.prog6.invoicing.core.CalculatePOChargeImpl;
import be.kdg.prog6.invoicing.events.Event;
import be.kdg.prog6.invoicing.events.PurchaseOrderInvoiceCommand;
import be.kdg.prog6.invoicing.events.SellerWarehousesEvent;
import be.kdg.prog6.invoicing.ports.in.CalculatePOChargeUseCase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class PurchaseOrderListener implements EventHandler<PurchaseOrderInvoiceCommand> {
    private static final Logger log = LoggerFactory.getLogger(PurchaseOrderListener.class);
    private final ObjectMapper objectMapper;
    private final CalculatePOChargeUseCase calculatePOCharge;

    public PurchaseOrderListener(ObjectMapper objectMapper, CalculatePOChargeUseCase calculatePOCharge) {
        this.objectMapper = objectMapper;
        this.calculatePOCharge = calculatePOCharge;
    }

    @Override
    public boolean appliesTo(EventCatalog eventCatalog) {
        return EventCatalog.PURCHASE_ORDER_INVOICE_REQUEST == eventCatalog;
    }


    @Override
    public Event map(String eventBody) {
        try {
            return objectMapper.readValue(eventBody, PurchaseOrderInvoiceCommand.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void handle(Event eventBody) {
        log.error("Event body recieved: {}", eventBody);
        calculatePOCharge.addNewPo((PurchaseOrderInvoiceCommand) eventBody);
    }
}
