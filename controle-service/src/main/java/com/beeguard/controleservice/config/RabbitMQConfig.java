package com.beeguard.controleservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_NAME = "alerte.queue";
    public static final String EXCHANGE_NAME = "beeguard.exchange";
    public static final String ROUTING_KEY = "alerte.routing.key";

    @Bean
    public Queue alerteQueue() {
        return new Queue(QUEUE_NAME, true);
    }

    @Bean
    public DirectExchange beeguardExchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding bindingAlerte(Queue alerteQueue, DirectExchange beeguardExchange) {
        return BindingBuilder.bind(alerteQueue).to(beeguardExchange).with(ROUTING_KEY);
    }
}