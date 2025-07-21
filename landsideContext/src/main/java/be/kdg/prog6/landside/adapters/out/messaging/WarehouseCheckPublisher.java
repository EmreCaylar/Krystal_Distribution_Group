package be.kdg.prog6.landside.adapters.out.messaging;

import be.kdg.prog6.common.events.AppointmentEvent;
import be.kdg.prog6.landside.adapters.out.messaging.commands.WarehouseCommand;
import be.kdg.prog6.landside.adapters.out.messaging.eventEntity.WeighInEvent;
import be.kdg.prog6.landside.ports.out.PublishingEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class WarehouseCheckPublisher implements PublishingEvent {

    private static final Logger log = LoggerFactory.getLogger(WarehouseCheckPublisher.class);
    private final RabbitTemplate rabbitTemplate;

    public WarehouseCheckPublisher(final RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public static final String WAREHOUSE_AVAILABLE_SPACE_TOPIC = "warehouse.events.topic";

    @Override
    public WarehouseCommand publishWeighIn(WeighInEvent deliveryDto) {
        final String routingKey = "create.appointment";

        var response = rabbitTemplate.convertSendAndReceive(WAREHOUSE_AVAILABLE_SPACE_TOPIC, routingKey, deliveryDto.toString());
        return WarehouseCommand.fromString(response.toString());
    }

    @Override
    public void publishWeighInNew(AppointmentEvent deliveryDto) {
        final String routingKey = "create.appointment";
        log.debug("Publishing weigh-in event: {}", deliveryDto.toString());

        rabbitTemplate.convertAndSend(WAREHOUSE_AVAILABLE_SPACE_TOPIC, routingKey, deliveryDto);
    }


}
