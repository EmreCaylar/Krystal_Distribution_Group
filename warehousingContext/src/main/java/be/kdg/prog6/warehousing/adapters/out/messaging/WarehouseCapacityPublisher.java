package be.kdg.prog6.warehousing.adapters.out.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.warehousing.events.events.WarehouseEvent;
import be.kdg.prog6.warehousing.ports.out.PublishWarehousePort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class WarehouseCapacityPublisher implements PublishWarehousePort {
    private static final Logger log = LoggerFactory.getLogger(WarehouseCapacityPublisher.class);
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public WarehouseCapacityPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public static final String WAREHOUSE_AVAILABLE_SPACE_ANSWER_TOPIC = "warehouse.events.answer.topic";

    @Override
    public void publishWarehouseCapacity(WarehouseEvent warehouseEvent) {
        final String routingKey = "create.appointment.answer";
        var eventheader = EventHeader.builder().eventID(UUID.randomUUID()).eventCatalog(EventCatalog.WAREHOUSE_SPACE_QUERY_ANSWER).build();
        try {

            rabbitTemplate.convertAndSend(WAREHOUSE_AVAILABLE_SPACE_ANSWER_TOPIC, routingKey,
                    EventMessage.builder()
                            .eventHeader(eventheader)
                            .eventBody(objectMapper.writeValueAsString(warehouseEvent))
                            .build());
        } catch (Exception e) {
            log.error("Error while publishing warehouse capacity event", e);
            throw new RuntimeException("Failed to publish warehouse capacity event", e);
        }

    }
}
