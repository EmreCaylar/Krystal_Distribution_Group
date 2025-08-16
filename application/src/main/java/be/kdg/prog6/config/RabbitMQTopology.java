package be.kdg.prog6.config;

import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.*;

@Configuration
public class RabbitMQTopology {
        public static final String WAREHOUSE_AVAILABLE_SPACE_TOPIC = "warehouse.events.topic";
        public static final String WAREHOUSE_EVENTS_QUEUE = "warehouse-queue";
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
                return BindingBuilder.bind(warehouseEventsQueue).to(warehouseEventsExchange).with("create.*");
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

        private static final String WATER_SIDE_EXCHANGE = "waterSideExchange";
        private static final String LOADING_SHIP_QUEUE = "loadingShipQueue";

        @Bean
        public TopicExchange shipLoadingExchange() {
                return new TopicExchange(WATER_SIDE_EXCHANGE);
        }

        @Bean
        public Queue LoadingShipQueue() {
                return new Queue(LOADING_SHIP_QUEUE);
        }

        @Bean
        public Binding shipInBinding(Queue LoadingShipQueue, TopicExchange shipLoadingExchange) {
                return BindingBuilder.bind(LoadingShipQueue)
                        .to(shipLoadingExchange)
                        .with("ship.#.load");
        }

        public static final String EXCHANGE = "warehousing.loading.exchange";
        public static final String ROUTING_KEY = "loading.completed";
        public static final String QUEUE = "waterside.loading.queue";

        @Bean
        public TopicExchange loadingExchange() {
                return new TopicExchange(EXCHANGE);
        }

        @Bean
        public Queue loadingQueue() {
                return new Queue(QUEUE);
        }

        @Bean
        public Binding loadingBinding() {
                return BindingBuilder
                        .bind(loadingQueue())
                        .to(loadingExchange())
                        .with("loading.completed");  // match publisher routing key
        }


        public static final String SELLER_REQUEST_QUEUE = "warehousing.seller.request";
        public static final String SELLER_EXCHANGE = "sellerExchange";
        public static final String SELLER_REQUEST_ROUTING_KEY = "seller.request";

        @Bean
        public Queue sellerRequestQueue() {
                return new Queue(SELLER_REQUEST_QUEUE);
        }

        @Bean
        public TopicExchange sellerExchange() {
                return new TopicExchange(SELLER_EXCHANGE);
        }

        @Bean
        public Binding sellerRequestBinding() {
                return BindingBuilder
                        .bind(sellerRequestQueue())
                        .to(sellerExchange())
                        .with(SELLER_REQUEST_ROUTING_KEY);
        }

        public static final String INVOICING_EXCHANGE = "invoicing.exchange";
        public static final String SELLER_WAREHOUSES_QUEUE = "seller.warehouses.queue";
        public static final String SELLER_WAREHOUSES = "seller.warehouses";

        @Bean
        public Exchange invoicingExchange() {
                return ExchangeBuilder.topicExchange(INVOICING_EXCHANGE)
                        .durable(true)
                        .build();
        }

        @Bean
        public Queue sellerWarehousesQueue() {
                return QueueBuilder.durable(SELLER_WAREHOUSES_QUEUE)
                        .build();
        }

        @Bean
        public Binding sellerWarehousesBinding(Queue sellerWarehousesQueue, Exchange invoicingExchange) {
                return BindingBuilder
                        .bind(sellerWarehousesQueue)
                        .to(invoicingExchange)
                        .with(SELLER_WAREHOUSES)
                        .noargs();
        }

        @Bean
        public Queue invoiceQueue() {
                return new Queue("purchase.order.invoice.queue", true);
        }

        @Bean
        public TopicExchange invoiceExchange() {
                return new TopicExchange("purchaseOrderInvoiceExchange");
        }

        @Bean
        public Binding invoiceBinding(Queue invoiceQueue, TopicExchange invoiceExchange) {
                return BindingBuilder.bind(invoiceQueue)
                        .to(invoiceExchange)
                        .with("invoice.*.purchaseorder");
        }
}
