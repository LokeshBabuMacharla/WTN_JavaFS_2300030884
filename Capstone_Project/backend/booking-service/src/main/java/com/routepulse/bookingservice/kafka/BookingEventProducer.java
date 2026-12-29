package com.routepulse.bookingservice.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class BookingEventProducer {
    private static final Logger log = LoggerFactory.getLogger(BookingEventProducer.class);
    private static final String TOPIC = "booking-events";
    private final KafkaTemplate<String, String> kafkaTemplate;

    public BookingEventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(String pnr, String payload) {
        try {
            kafkaTemplate.send(TOPIC, pnr, payload);
            log.info("Published Kafka event to {} for PNR {}", TOPIC, pnr);
        } catch (Exception ex) {
            log.warn("Kafka broker unavailable; event skipped for PNR {}: {}", pnr, ex.getMessage());
        }
    }
}
