package com.sms.marks.kafka;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class StudentEventConsumer {
    private static final Logger log = LoggerFactory.getLogger(StudentEventConsumer.class);

    @KafkaListener(topics = "student-events", groupId = "sms-marks-group")
    public void onStudentEvent(String message) {
        log.info("Marks Service received Kafka event: {}", message);
    }
}
