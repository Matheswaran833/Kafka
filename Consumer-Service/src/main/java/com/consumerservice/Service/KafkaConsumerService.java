package com.consumerservice.Service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

	@KafkaListener(topics = "user-events", groupId = "group1")
    public void consume(String message) {
        System.out.println("Received message: " + message);
    }
}
