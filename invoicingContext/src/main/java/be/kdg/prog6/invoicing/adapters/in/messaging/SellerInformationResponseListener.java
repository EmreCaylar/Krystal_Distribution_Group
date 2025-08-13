package be.kdg.prog6.invoicing.adapters.in.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.invoicing.adapters.in.EventHandler;
import be.kdg.prog6.invoicing.events.Event;
import be.kdg.prog6.invoicing.events.SellerWarehousesEvent;
import be.kdg.prog6.invoicing.ports.in.CalculateDailyAmountUseCase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SellerInformationResponseListener implements EventHandler<SellerWarehousesEvent> {
    private static final Logger log = LoggerFactory.getLogger(SellerInformationResponseListener.class);
    private final ObjectMapper objectMapper;
    private final CalculateDailyAmountUseCase calculateDailyAmount;

    public SellerInformationResponseListener(ObjectMapper objectMapper, CalculateDailyAmountUseCase calculateDailyAmount) {
        this.objectMapper = objectMapper;
        this.calculateDailyAmount = calculateDailyAmount;
    }

    @Override
    public boolean appliesTo(EventCatalog eventCatalog) {
        return EventCatalog.SELLER_REQUEST_ANSWER == eventCatalog;
    }

    @Override
    public Event map(String eventBody) {
        try {
            return objectMapper.readValue(eventBody, SellerWarehousesEvent.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void handle(Event eventBody) {
        log.info("Handling event: {} ", eventBody);
        calculateDailyAmount.processReceivedData((SellerWarehousesEvent) eventBody);
    }
}
