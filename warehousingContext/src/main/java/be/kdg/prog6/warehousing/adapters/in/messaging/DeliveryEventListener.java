package be.kdg.prog6.warehousing.adapters.in.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.warehousing.adapters.in.EventHandler;
import be.kdg.prog6.warehousing.events.commands.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseUUIDDeserializer;
import be.kdg.prog6.warehousing.events.Event;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class DeliveryEventListener implements EventHandler<IncomingShipmentCommand> {
    private static final Logger log = LoggerFactory.getLogger(DeliveryEventListener.class);
    private final ReceiveShipmentUseCase receiveShipmentUseCase;
    private final ObjectMapper objectMapper;


    public DeliveryEventListener(ReceiveShipmentUseCase receiveShipmentUseCase, ObjectMapper objectMapper) {
        this.receiveShipmentUseCase = receiveShipmentUseCase;
        this.objectMapper = objectMapper;
        // Register custom deserializer for WarehouseUUID
        SimpleModule module = new SimpleModule();
        module.addDeserializer(Warehouse.WarehouseUUID.class, new WarehouseUUIDDeserializer());
        objectMapper.registerModule(module);
    }

    @Override
    public boolean appliesTo(EventCatalog eventCatalog) {
        return EventCatalog.DELIVERY_CREATED == eventCatalog;
    }

    @Override
    public Event map(String eventBody) {
        try {
            return objectMapper.readValue(eventBody, IncomingShipmentCommand.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void handle(Event eventBody) {
        log.info("Handling event: {} ", eventBody);
        log.error("getting delivery");
        receiveShipmentUseCase.receiveShipment((IncomingShipmentCommand) eventBody);

    }
}
