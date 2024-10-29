//package be.kdg.prog6.warehousing.adapters.out.messaging;
//
//import be.kdg.prog6.warehousing.ports.out.PublishingEvent;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.stereotype.Component;
//
//@Component
//public class WarehouseCapacityPublish implements PublishingEvent {
//
//
//    private final RabbitTemplate rabbitTemplate;
//
//    public static final String WAREHOUSE_AVAILABLE_SPACE_TOPIC = "warehouse.events.topic";
//
//    public WarehouseCapacityPublish(RabbitTemplate rabbitTemplate) {
//        this.rabbitTemplate = rabbitTemplate;
//    }
//
//    @Override
//    public boolean publish(WarehouseEvent warehouseEvent) {
//        final String routingKey = "warehouse." + warehouseEvent;
//
////        logger.info("Notifying RabbitMQ: Truck in  {}", routingKey);
//
//        rabbitTemplate.convertAndSend(WAREHOUSE_AVAILABLE_SPACE_TOPIC, routingKey, warehouseEvent);
//
//        return false;
//    }
//}
