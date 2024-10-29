package be.kdg.prog6.landside.adapters.out.messaging;

import be.kdg.prog6.landside.adapters.out.messaging.commands.DeliveryCommand;
import be.kdg.prog6.landside.adapters.out.messaging.eventEntity.DeliveryEvent;
import be.kdg.prog6.landside.adapters.out.messaging.eventEntity.WeighInEvent;
import be.kdg.prog6.landside.ports.out.DeliveryEventPort;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class DeliveryAMQPPublisher implements DeliveryEventPort {
    private final RabbitTemplate rabbitTemplate;

    public static final String MATERIAL_DELIVERY_TOPIC = "delivery.events.topic";

    public DeliveryAMQPPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public DeliveryCommand publishDelivery(DeliveryEvent deliveryEvent) {
        final String routingKey = "create.delivery";
//
        var response = rabbitTemplate.convertSendAndReceive(MATERIAL_DELIVERY_TOPIC, routingKey, deliveryEvent.toString());
//        return DeliveryCommand.fromString(response.toString());
        return null;
    }
}
