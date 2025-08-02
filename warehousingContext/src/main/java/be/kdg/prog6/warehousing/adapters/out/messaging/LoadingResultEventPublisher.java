package be.kdg.prog6.warehousing.adapters.out.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.warehousing.events.LoadingCompletedEvent;
import be.kdg.prog6.warehousing.ports.out.PublishLoadingResult;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class LoadingResultEventPublisher implements PublishLoadingResult {
    private static final Logger log = LoggerFactory.getLogger(LoadingResultEventPublisher.class);
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public LoadingResultEventPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public static final String LOADING_COMPLETED_TOPIC = "warehousing.loading.exchange";
    public static final String ROUTING_KEY = "loading.completed";

    @Override
    public void publishLoadingResultEvent(LoadingCompletedEvent loadingCompletedEvent) {
        var eventHeader = EventHeader.builder().eventID(UUID.randomUUID()).eventCatalog(EventCatalog.LOADING_SHIP_STATUS).build();
        try {
            rabbitTemplate.convertAndSend(LOADING_COMPLETED_TOPIC,
                    ROUTING_KEY,
                    EventMessage.builder()
                            .eventHeader(eventHeader)
                            .eventBody(objectMapper.writeValueAsString(loadingCompletedEvent)).build());
        } catch (Exception e) {
            log.error("Error while publishing loading completed event", e);
            throw new RuntimeException(e);
        }

    }
}
