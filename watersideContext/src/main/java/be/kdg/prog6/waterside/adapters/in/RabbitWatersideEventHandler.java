package be.kdg.prog6.waterside.adapters.in;

import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.waterside.events.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RabbitWatersideEventHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitWatersideEventHandler.class);

    private static final String LOADING_STATUS_QUEUE = "waterside.loading.queue";

    private final List<EventHandler<? extends Event>> eventHandlers;

    public RabbitWatersideEventHandler(List<EventHandler<? extends Event>> eventHandlers) {
        this.eventHandlers = eventHandlers;
    }

    @RabbitListener(
            queues = LOADING_STATUS_QUEUE,
            messageConverter = "#{jackson2JsonMessageConverter}"
    )
    public void receiveLoadingStatusEvent(EventMessage eventMessage) {
        LOGGER.info("Received loading status event: {}", eventMessage);
        eventHandlers.stream()
                .filter(handler -> handler.appliesTo(eventMessage.getEventHeader().getEventType()))
                .forEach(handler -> handler.receive(eventMessage).handle(handler.map(eventMessage.getEventBody())));
    }
}
