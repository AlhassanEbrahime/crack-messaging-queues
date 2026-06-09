package project.local.rabbitmq.controller;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import project.local.rabbitmq.dto.MessageDto;
import project.local.rabbitmq.producer.Producer;


@RestController
@RequestMapping("json")
public class JsonController {

    private final Producer producer;

    public JsonController(@Qualifier("json-queue-producer") Producer producer) {
        this.producer = producer;
    }

    @PostMapping("produce")
    public ResponseEntity<String> produce(@RequestBody MessageDto message){
        producer.send(message);
        return ResponseEntity.ok().body("Message produced to the queue.....");
    }

}
