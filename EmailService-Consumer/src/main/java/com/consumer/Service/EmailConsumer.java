package com.consumer.Service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EmailConsumer {

	@Autowired
    private EmailService emailService;

    @KafkaListener(topics = "user-events", groupId = "email-service-group")
    public void consume(String message) {
        System.out.println("Received: " + message);

        try {
            JSONObject json = new JSONObject(message);
            String action = json.getString("action");
            String email = json.getString("email");
            String name = json.optString("name", "User");

            String subject = "User " + action + " Notification";
            String body = "Hello " + name + ", your account was " + action.toLowerCase() + "d successfully.";

            emailService.sendEmail(email, subject, body);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
