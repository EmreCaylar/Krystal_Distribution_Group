package be.kdg.prog6.warehousing.adapters.in.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.warehousing.adapters.in.EventHandler;
import be.kdg.prog6.warehousing.events.Event;
import be.kdg.prog6.warehousing.events.commands.SaleCommand;
import be.kdg.prog6.warehousing.ports.in.UnloadMaterialsIntoShipUseCase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SaleCommandListener implements EventHandler<SaleCommand> {
    private static final Logger log = LoggerFactory.getLogger(SaleCommandListener.class);
    private final ObjectMapper objectMapper;
    private final UnloadMaterialsIntoShipUseCase unloadMaterialsIntoShipUseCase;

    public SaleCommandListener(ObjectMapper objectMapper, UnloadMaterialsIntoShipUseCase unloadMaterialsIntoShipUseCase) {
        this.objectMapper = objectMapper;
        this.unloadMaterialsIntoShipUseCase = unloadMaterialsIntoShipUseCase;
    }

    @Override
    public boolean appliesTo(EventCatalog eventCatalog) {
        return EventCatalog.LOADING_SHIP_REQUEST == eventCatalog;
    }

    @Override
    public Event map(String eventBody) {
        try {
        return objectMapper.readValue(eventBody, SaleCommand.class);
    } catch (JsonProcessingException e) {
        throw new RuntimeException(e);
    }
    }

    @Override
    public void handle(Event eventBody) {
        log.info("Handling event: {} ", eventBody);
        unloadMaterialsIntoShipUseCase.unloadMaterialsIntoShip((SaleCommand) eventBody);
    }
}
