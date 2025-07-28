package be.kdg.prog6.landside.adapters.out.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.landside.events.eventEntity.AppointmentInformationCommand;
import be.kdg.prog6.landside.ports.out.PublishingEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class WarehouseCheckPublisher implements PublishingEvent {

    private static final Logger log = LoggerFactory.getLogger(WarehouseCheckPublisher.class);
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public WarehouseCheckPublisher(final RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public static final String WAREHOUSE_AVAILABLE_SPACE_TOPIC = "warehouse.events.topic";

//TODO: use appointmentEvent from landside instead of common
    @Override
    public void warehouseStorageQuery(AppointmentInformationCommand deliveryDto) {
        final String routingKey = "create.appointment";
        var eventHeader = EventHeader.builder().eventID(UUID.randomUUID()).eventCatalog(EventCatalog.WAREHOUSE_SPACE_QUERY).build();

        try {

            rabbitTemplate.convertAndSend(
                    WAREHOUSE_AVAILABLE_SPACE_TOPIC,
                    routingKey,
                    EventMessage.builder()
                        .eventHeader(eventHeader)
                        .eventBody(objectMapper.writeValueAsString(deliveryDto))
                        .build());
        }
        catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }


}
