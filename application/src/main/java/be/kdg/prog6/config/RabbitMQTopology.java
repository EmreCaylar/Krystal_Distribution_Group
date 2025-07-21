package be.kdg.prog6.config;

import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.*;

@Configuration
public class RabbitMQTopology {
//        public static final String AGENDA_ACTIVITY_EVENTS_FAN_OUT = "agenda.activity.events.fanout";
        public static final String WAREHOUSE_AVAILABLE_SPACE_TOPIC = "warehouse.events.topic";
//        public static final String WAREHOUSE_AVAILABLE_SPACE_RESPONSE_TOPIC = "warehouse.events.answer.fanout";
        public static final String WAREHOUSE_EVENTS_QUEUE = "warehouse-queue";
//        public static final String WAREHOUSE_EVENTS_ANSWER_QUEUE = "warehouse-answer-queue";
        public static final String MATERIAL_DELIVERY_TOPIC = "delivery.events.topic";
        public static final String DELIVERY_EVENTS_QUEUE = "delivery-queue";

        public static final String WAREHOUSE_AVAILABLE_SPACE_ANSWER_TOPIC = "warehouse.events.answer.topic";
        public static final String WAREHOUSE_EVENTS_ANSWER_QUEUE = "warehouse-answer-queue";


        @Bean
        TopicExchange warehouseEventsExchange() {
                return new TopicExchange(WAREHOUSE_AVAILABLE_SPACE_TOPIC);

        }

        @Bean
        Queue warehouseEventsQueue() {
                return new Queue(WAREHOUSE_EVENTS_QUEUE);
        }

        @Bean
        Binding eventsBindingWarehouse(TopicExchange warehouseEventsExchange, Queue warehouseEventsQueue) {
                return BindingBuilder.bind(warehouseEventsQueue).to(warehouseEventsExchange).with("create.appointment");
        }





        @Bean
        TopicExchange warehouseEventsResponseExchange() {
                return new TopicExchange(WAREHOUSE_AVAILABLE_SPACE_ANSWER_TOPIC);

        }

        @Bean
        Queue warehouseEventsResponseQueue() {
                return new Queue(WAREHOUSE_EVENTS_ANSWER_QUEUE);
        }

        @Bean
        Binding eventsBindingWarehouseResponse(TopicExchange warehouseEventsResponseExchange, Queue warehouseEventsResponseQueue) {
                return BindingBuilder.bind(warehouseEventsResponseQueue).to(warehouseEventsResponseExchange).with("create.appointment.answer");
        }



        @Bean
        TopicExchange deliveryEventsExchange() {
                return new TopicExchange(MATERIAL_DELIVERY_TOPIC);

        }

        @Bean
        Queue deliveryEventsQueue() {
                return new Queue(DELIVERY_EVENTS_QUEUE);
        }

        @Bean
        Binding eventsBindingDelivery(TopicExchange deliveryEventsExchange, Queue deliveryEventsQueue) {
                return BindingBuilder.bind(deliveryEventsQueue).to(deliveryEventsExchange).with("create.delivery");
        }

//        @Bean
//        TopicExchange warehouseEventAnswer(){
//                return new TopicExchange(WAREHOUSE_AVAILABLE_SPACE_RESPONSE_TOPIC);
//        }
//
//        @Bean
//        Queue warehouseEventsAnswerQueue() {
//                return new Queue(WAREHOUSE_EVENTS_ANSWER_QUEUE);
//        }
//
//
//        @Bean
//        Binding eventsBindingWarehouseAnswer(TopicExchange warehouseEventsExchange, Queue warehouseEventsQueue) {
//                return BindingBuilder.bind(warehouseEventsQueue).to(warehouseEventsExchange).with("warehouse.#");
//        }

}
