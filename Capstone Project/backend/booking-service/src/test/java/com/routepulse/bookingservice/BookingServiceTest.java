package com.routepulse.bookingservice;

import com.routepulse.bookingservice.dto.CreateBookingRequest;
import com.routepulse.bookingservice.entity.Booking;
import com.routepulse.bookingservice.repository.BookingRepository;
import com.routepulse.bookingservice.service.BookingService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.kafka.core.KafkaTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class BookingServiceTest {

    @Test
    @SuppressWarnings("unchecked")
    void createAndCancelBookingShouldApplyPromoAndGeneratePnr() {
        BookingRepository repo = Mockito.mock(BookingRepository.class);
        KafkaTemplate<String, String> kafka = Mockito.mock(KafkaTemplate.class);
        BookingService service = new BookingService(repo, kafka);

        when(repo.findByScheduleIdAndJourneyDateAndStatus(any(), any(), any())).thenReturn(Collections.emptyList());
        when(repo.save(any(Booking.class))).thenAnswer(inv -> inv.getArgument(0));

        CreateBookingRequest req = new CreateBookingRequest(
                1L, 2L, LocalDate.of(2026, 12, 29),
                List.of("L7", "L8"), "Benz Circle", "Gachibowli",
                new BigDecimal("799.00"), "PULSE150");

        Booking created = service.createBooking(req);
        assertTrue(created.getPnr().startsWith("RP"));
        assertEquals("CONFIRMED", created.getStatus());
        assertEquals(new BigDecimal("1448.00"), created.getTotalAmount());

        when(repo.findByPnr(created.getPnr())).thenReturn(Optional.of(created));
        Booking cancelled = service.cancelBooking(created.getPnr());
        assertEquals("CANCELLED", cancelled.getStatus());
    }
}
