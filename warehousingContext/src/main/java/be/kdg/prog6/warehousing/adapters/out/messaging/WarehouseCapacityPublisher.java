package be.kdg.prog6.warehousing.adapters.out.messaging;

import be.kdg.prog6.common.events.WarehouseEvent;
import be.kdg.prog6.warehousing.ports.out.PublishWarehousePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class WarehouseCapacityPublisher implements PublishWarehousePort {
    private static final Logger log = LoggerFactory.getLogger(WarehouseCapacityPublisher.class);
    private final RabbitTemplate rabbitTemplate;

    public WarehouseCapacityPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public static final String WAREHOUSE_AVAILABLE_SPACE_ANSWER_TOPIC = "warehouse.events.answer.topic";

    @Override
    public void publishWarehouseCapacity(WarehouseEvent warehouseEvent) {
        final String routingKey = "create.appointment.answer";
        log.debug("Publishing warehouse capacity event: {}", warehouseEvent.toString());
        rabbitTemplate.convertAndSend(WAREHOUSE_AVAILABLE_SPACE_ANSWER_TOPIC, routingKey, warehouseEvent);

    }
}
