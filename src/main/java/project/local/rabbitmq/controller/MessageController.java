package project.local.rabbitmq.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import project.local.rabbitmq.producer.QueueProducer;

@RestController
@RequiredArgsConstructor
@RequestMapping("message")
public class MessageController {

    private final QueueProducer producer;

    @PostMapping("produce")
    public ResponseEntity<String> sendMessage(@RequestParam("message") String message){
        producer.send(message);
        return ResponseEntity.ok().body("Message produced to the queue.....");
    }
}
