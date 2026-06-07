package project.local.rabbitmq.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import project.local.rabbitmq.config.QueueConfig;

@Slf4j
@Service
@RequiredArgsConstructor
public class QueueProducer {

    private final QueueConfig queueConfig;
    private final RabbitTemplate rabbitTemplate;

    public void send(String message){
        log.info("Message sent -> %s {}",message);
        rabbitTemplate.convertAndSend(queueConfig.getExchange(), queueConfig.getRoutingKey(), message);
    }



}
