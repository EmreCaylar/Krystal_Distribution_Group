package be.kdg.prog6.landside.adapters.in.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.landside.events.WarehouseStorageEvent;

import be.kdg.prog6.landside.adapters.in.EventHandler;
import be.kdg.prog6.landside.events.Event;
import be.kdg.prog6.landside.ports.in.ProcessAppointmentUseCase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class WarehouseCheckResponseListener implements EventHandler<WarehouseStorageEvent> {
    private final ProcessAppointmentUseCase processAppointmentUseCase;
    private final ObjectMapper objectMapper;

    public WarehouseCheckResponseListener(ProcessAppointmentUseCase makeAppointmentUseCase, ObjectMapper objectMapper) {
        this.processAppointmentUseCase = makeAppointmentUseCase;
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean appliesTo(EventCatalog eventCatalog) {
        return EventCatalog.WAREHOUSE_SPACE_QUERY_ANSWER == eventCatalog;
    }

    @Override
    public Event map(String eventBody) {
        System.out.println("Handling event: " + eventBody);
        try {
            return objectMapper.readValue(eventBody, WarehouseStorageEvent.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void handle(Event eventBody) {

        System.out.println("Received WarehouseCommand: " + eventBody);
        // Here you can process the command as needed
        // For example, you might want to log it or pass it to another service
        processAppointmentUseCase.processWarehouseEvent((WarehouseStorageEvent) eventBody);
    }
}


