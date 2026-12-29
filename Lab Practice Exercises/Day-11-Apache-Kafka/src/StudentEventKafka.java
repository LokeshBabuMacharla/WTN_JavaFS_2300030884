package com.klu.lab.day11;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class StudentEventKafka {
    private final KafkaTemplate<String, String> template;
    public StudentEventKafka(KafkaTemplate<String, String> template) { this.template = template; }

    public void publish(String msg) {
        template.send("student-events", msg);
    }

    @KafkaListener(topics = "student-events", groupId = "wtn-group")
    public void consume(String msg) {
        System.out.println("Received Kafka event: " + msg);
    }
}
