package com.routepulse.notificationservice.kafka;

import com.routepulse.notificationservice.entity.NotificationLog;
import com.routepulse.notificationservice.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BookingEventListener {

    private static final Logger log = LoggerFactory.getLogger(BookingEventListener.class);
    private final NotificationRepository repository;

    public BookingEventListener(NotificationRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "booking-events", groupId = "routepulse-notifications")
    public void onBookingEvent(String message) {
        log.info("Consumed Kafka booking-events message: {}", message);
        NotificationLog entry = new NotificationLog();
        entry.setChannel("EMAIL+SMS");
        entry.setEventType(message.contains("CANCELLED") ? "BOOKING_CANCELLED" : "BOOKING_CONFIRMED");
        entry.setPayload(message);
        repository.save(entry);
    }
}
