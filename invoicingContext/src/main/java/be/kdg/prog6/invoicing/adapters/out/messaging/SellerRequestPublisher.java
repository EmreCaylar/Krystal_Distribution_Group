package be.kdg.prog6.invoicing.adapters.out.messaging;

import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.invoicing.events.SellerRequestEvent;
import be.kdg.prog6.invoicing.ports.out.SellerRequestPublisherPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.common.events.EventMessage;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SellerRequestPublisher implements SellerRequestPublisherPort {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public SellerRequestPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void publishSellerRequest() {
        final String routingKey = "seller.request";
        var eventHeader = EventHeader.builder()
                .eventID(UUID.randomUUID())
                .eventCatalog(EventCatalog.SELLER_REQUEST)
                .build();

        // Empty payload as JSON string
        SellerRequestEvent sellerRequestEvent= new SellerRequestEvent("get sellers");
        String exchange = "sellerExchange";

        try {
            rabbitTemplate.convertAndSend(
                    exchange,
                    routingKey,
                    EventMessage.builder()
                        .eventHeader(eventHeader)
                        .eventBody(objectMapper.writeValueAsString(sellerRequestEvent))
                        .build()
            );

        } catch (JsonProcessingException e) {
            // Log and handle appropriately
            e.printStackTrace();
        }
    }
}
