package be.kdg.prog6.waterside.adapters.out.messaging;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.waterside.events.PurchaseOrderInvoiceCommand;
import be.kdg.prog6.waterside.ports.out.PublishPurchaseOrderPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class InvoiceInformationPublisher implements PublishPurchaseOrderPort {
    private static final Logger log = LoggerFactory.getLogger(InvoiceInformationPublisher.class);
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;
    private static final String PURCHASEORDERINVOICEEXCHANGE = "purchaseOrderInvoiceExchange";

    public InvoiceInformationPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void publishPurchaseOrderInvoiceCommand(PurchaseOrderInvoiceCommand purchaseOrderInvoiceCommand) {
        String routingKey = "invoice." + purchaseOrderInvoiceCommand.getPurchaseId() + ".purchaseorder";


        var eventHeader = EventHeader.builder()
                .eventID(UUID.randomUUID())
                .eventCatalog(EventCatalog.PURCHASE_ORDER_INVOICE_REQUEST) // Use correct enum value
                .build();

        log.info("Publishing PurchaseOrderInvoiceCommand {} to exchange: {}, with routing key: {}",
                purchaseOrderInvoiceCommand,
                PURCHASEORDERINVOICEEXCHANGE, routingKey);

        try {
            rabbitTemplate.convertAndSend(
                    PURCHASEORDERINVOICEEXCHANGE,
                    routingKey,
                    EventMessage.builder()
                            .eventHeader(eventHeader)
                            .eventBody(objectMapper.writeValueAsString(purchaseOrderInvoiceCommand))
                            .build()
            );
        } catch (Exception e) {
            log.error("Failed to publish PurchaseOrderInvoiceCommand for Invoice ID: {}. Error: {}",
                    purchaseOrderInvoiceCommand.getPurchaseId(), e.getMessage());
            throw new RuntimeException("Failed to publish purchase order invoice command", e);
        }
    }

}
