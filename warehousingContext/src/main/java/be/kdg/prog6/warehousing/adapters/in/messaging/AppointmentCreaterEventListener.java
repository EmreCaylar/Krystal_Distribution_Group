package be.kdg.prog6.warehousing.adapters.in.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.warehousing.adapters.in.EventHandler;
import be.kdg.prog6.warehousing.events.commands.AppointmentCreationCommand;
import be.kdg.prog6.warehousing.events.Event;
import be.kdg.prog6.warehousing.ports.in.WarehouseCurrentCapacityUseCase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class AppointmentCreaterEventListener implements EventHandler<AppointmentCreationCommand> {
    private final ObjectMapper objectMapper;
    private static final Logger log = LoggerFactory.getLogger(AppointmentCreaterEventListener.class);
    private final WarehouseCurrentCapacityUseCase wareHouseUseCase;

    public AppointmentCreaterEventListener(ObjectMapper objectMapper, WarehouseCurrentCapacityUseCase wareHouseUseCase) {
        this.objectMapper = objectMapper;
        this.wareHouseUseCase = wareHouseUseCase;
    }


    @Override
    public boolean appliesTo(EventCatalog eventCatalog) {
        return EventCatalog.WAREHOUSE_SPACE_QUERY == eventCatalog;
    }

    @Override
    public Event map(String eventBody) {

        System.out.println("Handling event: " + eventBody);
        try {
            return objectMapper.readValue(eventBody, AppointmentCreationCommand.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void handle(Event eventBody) {
        log.error("Handling event: {} ", eventBody);
        wareHouseUseCase.getCurrentCapacityPercentage((AppointmentCreationCommand) eventBody);
    }
}
