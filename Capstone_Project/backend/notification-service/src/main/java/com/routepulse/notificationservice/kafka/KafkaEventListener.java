package com.routepulse.notificationservice.kafka;

import com.routepulse.notificationservice.service.EmailNotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class KafkaEventListener {
    private static final Logger log = LoggerFactory.getLogger(KafkaEventListener.class);
    private static final Pattern EMAIL_PATTERN = Pattern.compile("\"email\"\\s*:\\s*\"([^\"]+)\"");
    private final EmailNotificationService emailService;

    public KafkaEventListener(EmailNotificationService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "booking-events", groupId = "routepulse-notification-group")
    public void onBookingEvent(String payload) {
        log.info("Received booking event: {}", payload);
        String email = extractEmail(payload);
        emailService.recordAndSend("KAFKA+EMAIL", "booking-events", email,
                "RoutePulse Booking Update", payload);
    }

    @KafkaListener(topics = "payment-events", groupId = "routepulse-notification-group")
    public void onPaymentEvent(String payload) {
        log.info("Received payment event: {}", payload);
        emailService.recordAndSend("KAFKA", "payment-events", "passenger",
                "RoutePulse Payment Confirmation", payload);
    }

    private String extractEmail(String payload) {
        Matcher m = EMAIL_PATTERN.matcher(payload == null ? "" : payload);
        return m.find() ? m.group(1) : "passenger";
    }
}
