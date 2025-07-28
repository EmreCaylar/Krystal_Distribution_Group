package be.kdg.prog6.landside.adapters.in.messaging;

import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.landside.adapters.in.EventHandler;
import be.kdg.prog6.landside.events.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RabbitLandsideEventHandler {
    private static final String warehouseStockQueue = "warehouse-answer-queue";

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitLandsideEventHandler.class);
    private final List<EventHandler<? extends Event>> eventHandlers;

    public RabbitLandsideEventHandler(List<EventHandler<? extends Event>> eventHandlers) {
        this.eventHandlers = eventHandlers;
    }

    @RabbitListener(queues = warehouseStockQueue, messageConverter = "#{jackson2JsonMessageConverter}")
    public void receiveEventMessage(EventMessage eventMessage) {
        LOGGER.info(eventMessage.toString());
        eventHandlers.stream().filter(eventHandler ->
                        eventHandler.appliesTo(eventMessage.getEventHeader().getEventType()))
                .forEach(eventHandler ->
                        eventHandler.receive(eventMessage).handle(eventHandler.map(eventMessage.getEventBody())));
    }
}
