package com.routepulse.paymentservice.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventProducer {
    private static final Logger log = LoggerFactory.getLogger(PaymentEventProducer.class);
    private static final String TOPIC = "payment-events";
    private final KafkaTemplate<String, String> kafkaTemplate;

    public PaymentEventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(String pnr, String payload) {
        try {
            kafkaTemplate.send(TOPIC, pnr, payload);
            log.info("Published payment event to {} for PNR {}", TOPIC, pnr);
        } catch (Exception ex) {
            log.warn("Kafka broker unavailable; payment event skipped for PNR {}: {}", pnr, ex.getMessage());
        }
    }
}
