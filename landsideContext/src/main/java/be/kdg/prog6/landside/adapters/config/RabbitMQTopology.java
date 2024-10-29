//package be.kdg.prog6.landside.adapters.config;
//
//import org.springframework.amqp.core.*;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class RabbitMQTopology {
////        public static final String AGENDA_ACTIVITY_EVENTS_FAN_OUT = "agenda.activity.events.fanout";
//        public static final String WAREHOUSE_AVAILABLE_SPACE_TOPIC = "warehouse.events.topic";
//        public static final String WAREHOUSE_EVENTS_QUEUE = "warehouse-queue";
//
//
//        @Bean
//        TopicExchange warehouseEventsExchange() {
//                return new TopicExchange(WAREHOUSE_AVAILABLE_SPACE_TOPIC);
//
//        }
//
//        @Bean
//        Queue warehouseEventsQueue() {
//                return new Queue(WAREHOUSE_EVENTS_QUEUE);
//        }
//
//        @Bean
//        Binding eventsBinding(TopicExchange warehouseEventsExchange, Queue warehouseEventsQueue) {
//                return BindingBuilder.bind(warehouseEventsQueue).to(warehouseEventsExchange).with("truck.*.whatever.in");
//        }
//
//}
