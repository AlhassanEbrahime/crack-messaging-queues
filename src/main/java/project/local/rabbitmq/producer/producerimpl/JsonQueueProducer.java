package project.local.rabbitmq.producer.producerimpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import project.local.rabbitmq.config.QueueConfig;
import project.local.rabbitmq.producer.Producer;

@Slf4j
@Qualifier("json-queue-producer")
@Service
@RequiredArgsConstructor
public class JsonQueueProducer implements Producer {

    private final QueueConfig queueConfig;
    private final RabbitTemplate rabbitTemplate;


    @Override
    public void send(Object event) {
        rabbitTemplate.convertAndSend(queueConfig.getExchange(), queueConfig.getJsonRoutingKey(), event);
    }


}