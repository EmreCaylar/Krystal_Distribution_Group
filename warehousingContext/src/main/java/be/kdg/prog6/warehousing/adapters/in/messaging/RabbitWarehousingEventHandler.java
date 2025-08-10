package be.kdg.prog6.warehousing.adapters.in.messaging;

import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.warehousing.adapters.in.EventHandler;
import be.kdg.prog6.warehousing.events.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RabbitWarehousingEventHandler {
    private static final String truckWeightedInQueue = "warehouse-queue";
    private static final String loadingShipQueue = "loadingShipQueue";
    private static final String sellerRequestQueue = "warehousing.seller.request";


    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitWarehousingEventHandler.class);
    private final List<EventHandler<? extends Event>> eventHandlers;

    public RabbitWarehousingEventHandler(List<EventHandler<? extends Event>> eventHandlers) {
        this.eventHandlers = eventHandlers;
    }
    @RabbitListener(queues = {truckWeightedInQueue, loadingShipQueue, sellerRequestQueue}, messageConverter = "#{jackson2JsonMessageConverter}")
    public void receiveEventMessage(EventMessage eventMessage) {
        LOGGER.info(eventMessage.toString());
        eventHandlers.stream().filter(eventHandler ->
                        eventHandler.appliesTo(eventMessage.getEventHeader().getEventType()))
                .forEach(eventHandler ->
                        eventHandler.receive(eventMessage).handle(eventHandler.map(eventMessage.getEventBody())));
    }


}
