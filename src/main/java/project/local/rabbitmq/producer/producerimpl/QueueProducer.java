package project.local.rabbitmq.producer.producerimpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import project.local.rabbitmq.config.QueueConfig;
import project.local.rabbitmq.producer.Producer;


@Primary
@Qualifier("init-queue-producer")
@Slf4j
@Service
@RequiredArgsConstructor
public class QueueProducer implements Producer {

    private final QueueConfig queueConfig;
    private final RabbitTemplate rabbitTemplate;

    @Override
    public void send(Object event) {
        log.info("Message is being sent to queue: {}", event);
        rabbitTemplate.convertAndSend(queueConfig.getExchange(), queueConfig.getInitialRoutingKey(), event);
    }

}
