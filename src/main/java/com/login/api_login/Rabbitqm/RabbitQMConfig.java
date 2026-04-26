package com.login.api_login.Rabbitqm;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitQMConfig {
    public static final String FILA_EMAIL = "fila-email";


    @Bean
    public Queue filaEmail(){
        return new Queue(FILA_EMAIL, true);
    }

    @SuppressWarnings("removal")
    @Bean
    public Jackson2JsonMessageConverter messageConverter(){
        return new Jackson2JsonMessageConverter();
    }
}
