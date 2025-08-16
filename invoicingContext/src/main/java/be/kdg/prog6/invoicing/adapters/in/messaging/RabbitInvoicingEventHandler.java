package be.kdg.prog6.invoicing.adapters.in.messaging;

import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.invoicing.adapters.in.EventHandler;
import be.kdg.prog6.invoicing.events.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RabbitInvoicingEventHandler {
    private static final String sellerWarehouseQueue = "seller.warehouses.queue";

    private static final String purchageOrderInvoiceQueue = "purchase.order.invoice.queue";
    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitInvoicingEventHandler.class);
    private final List<EventHandler<? extends Event>> eventHandlers;

    public RabbitInvoicingEventHandler(List<EventHandler<? extends Event>> eventHandlers) {
        this.eventHandlers = eventHandlers;
    }

    @RabbitListener(queues = {sellerWarehouseQueue, purchageOrderInvoiceQueue}, messageConverter = "#{jackson2JsonMessageConverter}")
    public void receiveEventMessage(EventMessage eventMessage) {
        LOGGER.info(eventMessage.toString());
        eventHandlers.stream().filter(eventHandler ->
                        eventHandler.appliesTo(eventMessage.getEventHeader().getEventType()))
                .forEach(eventHandler ->
                        eventHandler.receive(eventMessage).handle(eventHandler.map(eventMessage.getEventBody())));
    }
}
