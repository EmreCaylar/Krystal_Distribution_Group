package be.kdg.prog6.warehousing.adapters.out.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.events.events.SellerWarehousesEvent;
import be.kdg.prog6.warehousing.ports.out.PublishSellerInformationPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
public class WarehousingActivitiesPublisher implements PublishSellerInformationPort {
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public WarehousingActivitiesPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void publish(SellerWarehousesEvent information) {

        final String routingKey = "seller.warehouses";
        var eventHeader = EventHeader.builder().eventID(UUID.randomUUID()).eventCatalog(EventCatalog.SELLER_REQUEST_ANSWER).build();
        try {

            // Send to queue (configure exchange + routing key properly)
            rabbitTemplate.convertAndSend(
                    "invoicing.exchange",
                    routingKey,
                    EventMessage.builder()
                            .eventHeader(eventHeader)
                            .eventBody(objectMapper.writeValueAsString(information))
                            .build());

        } catch (Exception e) {
            throw new RuntimeException("Failed to publish seller warehouses", e);
        }
    }
}
