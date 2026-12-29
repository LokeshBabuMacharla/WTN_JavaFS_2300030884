package com.routepulse.notificationservice;

import com.routepulse.notificationservice.kafka.KafkaEventListener;
import com.routepulse.notificationservice.service.EmailNotificationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {
    @Mock EmailNotificationService emailService;
    @InjectMocks KafkaEventListener listener;

    @Test
    void bookingEventDispatchesEmailAndLogs() {
        listener.onBookingEvent("{\"event\":\"BOOKING_CONFIRMED\",\"email\":\"lokesh@klu.in\"}");
        verify(emailService).recordAndSend(eq("KAFKA+EMAIL"), eq("booking-events"), eq("lokesh@klu.in"), anyString(), anyString());
    }
}
