package be.kdg.prog6.waterside.adapters.in.dto;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.waterside.events.Event;
import be.kdg.prog6.waterside.events.LoadingCompletedEvent;
import be.kdg.prog6.waterside.ports.in.WrapUpLoadingShipUseCase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import be.kdg.prog6.waterside.adapters.in.EventHandler;

@Component
public class LoadingStatusListener implements EventHandler<LoadingCompletedEvent> {
    private final WrapUpLoadingShipUseCase wrapUpLoadingShipUseCase;

    private static final Logger log = LoggerFactory.getLogger(LoadingStatusListener.class);
    private final ObjectMapper objectMapper;

    public LoadingStatusListener(WrapUpLoadingShipUseCase wrapUpLoadingShipUseCase, ObjectMapper objectMapper) {
        this.wrapUpLoadingShipUseCase = wrapUpLoadingShipUseCase;
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean appliesTo(EventCatalog eventCatalog) {
        return EventCatalog.LOADING_SHIP_STATUS == eventCatalog;
    }

    @Override
    public Event map(String eventBody) {
        try {
            return objectMapper.readValue(eventBody, LoadingCompletedEvent.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void handle(Event eventBody) {
        log.error("Handling loading event completed");
        wrapUpLoadingShipUseCase.WrapUpShip((LoadingCompletedEvent) eventBody);
    }
}
