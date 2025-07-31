package be.kdg.prog6.waterside.adapters.out.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.waterside.events.LoadShipRequestCommand;
import be.kdg.prog6.waterside.ports.out.LoadingShipPublishPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class LoadShipmentRequestPublisher implements LoadingShipPublishPort {
    private static final Logger log = LoggerFactory.getLogger(LoadShipmentRequestPublisher.class);
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    private static final String SHIP_LOADING_EXCHANGE = "waterSideExchange";

    public LoadShipmentRequestPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void publishLoadingShipEvent(LoadShipRequestCommand loadShipRequestCommand) {
        String routingKey = "ship." + loadShipRequestCommand.shippingOrderId() + ".load";
        var eventHeader = EventHeader.builder()
                .eventID(UUID.randomUUID())
                .eventCatalog(EventCatalog.LOADING_SHIP_REQUEST)
                .build();
        log.info("Publishing LoadShipRequestCommand to queue: {}, with routing key: {}", SHIP_LOADING_EXCHANGE, routingKey);
        try {

            rabbitTemplate.convertAndSend(SHIP_LOADING_EXCHANGE,
                    routingKey,
                    EventMessage.builder()
                            .eventHeader(eventHeader)
                            .eventBody(objectMapper.writeValueAsString(loadShipRequestCommand))
                            .build()
            );
        } catch (Exception e) {
            log.error("Failed to publish LoadShipRequestCommand for Shipping Order ID: {}. Error: {}", loadShipRequestCommand.shippingOrderId(), e.getMessage());
            throw new RuntimeException("Failed to publish load ship command", e);
        }
    }
}
