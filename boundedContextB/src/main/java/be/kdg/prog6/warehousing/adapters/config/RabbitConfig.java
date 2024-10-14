package be.kdg.prog6.warehousing.adapters.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    @Bean
    public Queue materialQueue() {
        return new Queue("MaterialQueue", false);
    }
}
