package be.kdg.prog6.warehousing.adapters.in.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.warehousing.adapters.in.EventHandler;
import be.kdg.prog6.warehousing.events.Event;
import be.kdg.prog6.warehousing.events.events.SellerRequestEvent;
import be.kdg.prog6.warehousing.ports.in.FetchDataForInvoicingUseCase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SellerRequestListener implements EventHandler<SellerRequestEvent> {

    private static final Logger log = LoggerFactory.getLogger(SellerRequestListener.class);
    private final ObjectMapper objectMapper;
    private final FetchDataForInvoicingUseCase fetchDataForInvoicing;

    public SellerRequestListener(ObjectMapper objectMapper, FetchDataForInvoicingUseCase fetchDataForInvoicing) {
        this.objectMapper = objectMapper;
        this.fetchDataForInvoicing = fetchDataForInvoicing;
    }


    @Override
    public boolean appliesTo(EventCatalog eventCatalog) {
        return EventCatalog.SELLER_REQUEST == eventCatalog;
    }

    @Override
    public Event map(String eventBody) {

        try {
            return objectMapper.readValue(eventBody, SellerRequestEvent.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void handle(Event eventBody) {
        log.info("Received request to fetch all sellers");
        fetchDataForInvoicing.fetchData();
    }
}
