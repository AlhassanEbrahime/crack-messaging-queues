package project.local.rabbitmq.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
@Setter
public class QueueConfig {

    @Value("${queue.initial-queue.name}")
    private String queue;

    @Value("${queue.json-queue.name}")
    private String jsonQueue;

    @Value("${queue.exchange.initial-exchange}")
    private String exchange;

    @Value("${queue.initial-queue.routing-key}")
    private String initialRoutingKey;

    @Value("${queue.json-queue.routing-key}")
    private String jsonRoutingKey;

    @Bean
    public Queue initialQueue() {
        return new Queue(queue);
    }

    @Bean
    public Queue jsonQueue(){
        return new Queue(jsonQueue);
    }


    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchange);
    }

    @Bean
    public Binding applyInitialBinding() {
        return BindingBuilder.bind(initialQueue())
                .to(exchange())
                .with(initialRoutingKey);
    }

    @Bean
    public Binding applyJsonBinding() {
        return BindingBuilder.bind(jsonQueue())
                .to(exchange())
                .with(jsonRoutingKey);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }


    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter());
        return rabbitTemplate;
    }

}
