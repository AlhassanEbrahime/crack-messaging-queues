package project.local.rabbitmq.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class QueueConsumer {


    @RabbitListener(queues = {"${queue.initial-queue.name}"})
    public void consume(String message){
        log.info("Received Message : {}", message);
    }
}
