package be.kdg.prog6.landside.adapters.out.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.landside.events.eventEntity.DeliveryEvent;
import be.kdg.prog6.landside.ports.out.DeliveryEventPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class DeliveryAMQPPublisher implements DeliveryEventPort {
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public static final String MATERIAL_DELIVERY_TOPIC = "warehouse.events.topic";

    public DeliveryAMQPPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void publishDelivery(DeliveryEvent deliveryEvent) {
        final String routingKey = "create.delivery";
        var eventHeader = EventHeader.builder().eventID(UUID.randomUUID()).eventCatalog(EventCatalog.DELIVERY_CREATED).build();
        try {

            rabbitTemplate.convertAndSend(MATERIAL_DELIVERY_TOPIC,
                    routingKey,
                    EventMessage.builder()
                            .eventHeader(eventHeader)
                            .eventBody(objectMapper.writeValueAsString(deliveryEvent))
                            .build()
            );
        }catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
