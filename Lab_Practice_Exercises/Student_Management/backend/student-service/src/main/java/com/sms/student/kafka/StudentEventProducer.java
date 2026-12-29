package com.sms.student.kafka;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class StudentEventProducer {
    private static final Logger log = LoggerFactory.getLogger(StudentEventProducer.class);
    private final KafkaTemplate<String, String> kafkaTemplate;

    public StudentEventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(String rollNumber, String eventType, String name) {
        try {
            String msg = eventType + " | rollNumber=" + rollNumber + " | name=" + name;
            kafkaTemplate.send("student-events", rollNumber, msg);
            log.info("Kafka sent: {}", msg);
        } catch (Exception ex) {
            log.warn("Kafka unavailable; skipping event for {}: {}", rollNumber, ex.getMessage());
        }
    }
}
