package com.routepulse.bookingservice;

import com.routepulse.bookingservice.kafka.BookingEventProducer;
import com.routepulse.bookingservice.model.Booking;
import com.routepulse.bookingservice.repository.BookingRepository;
import com.routepulse.bookingservice.service.BookingService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {
    @Mock BookingRepository repo;
    @Mock BookingEventProducer producer;
    @InjectMocks BookingService service;

    @Test
    void cancelCalculates85PercentRefund() {
        Booking b = new Booking();
        b.setPnr("RP123456");
        b.setTotalAmount(1000.0);
        b.setPassengerEmail("lokesh@klu.in");
        b.setStatus("CONFIRMED");
        when(repo.findByPnr("RP123456")).thenReturn(Optional.of(b));
        when(repo.save(any(Booking.class))).thenAnswer(i -> i.getArgument(0));

        Booking cancelled = service.cancel("RP123456");
        assertEquals("CANCELLED", cancelled.getStatus());
        assertEquals(850.0, cancelled.getRefundAmount());
        verify(producer, times(1)).publish(eq("RP123456"), anyString());
    }
}
