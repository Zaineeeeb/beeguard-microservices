package com.beeguard.alerteservice.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_NAME = "alerte.queue";

    // Declare la file si elle n'existe pas encore au demarrage d'alerte-service
    @Bean
    public Queue alerteQueue() {
        return new Queue(QUEUE_NAME, true);
    }
}
