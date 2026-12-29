package com.routepulse.bookingservice.controller;

import com.routepulse.bookingservice.dto.CreateBookingRequest;
import com.routepulse.bookingservice.entity.Booking;
import com.routepulse.bookingservice.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("service", "booking-service", "status", "UP");
    }

    @PostMapping
    public ResponseEntity<Booking> create(@Valid @RequestBody CreateBookingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.createBooking(request));
    }

    @GetMapping("/{pnr}")
    public Booking getByPnr(@PathVariable String pnr) {
        return bookingService.getByPnr(pnr);
    }

    @GetMapping("/user/{userId}")
    public List<Booking> history(@PathVariable Long userId) {
        return bookingService.getHistoryForUser(userId);
    }

    @PostMapping("/{pnr}/cancel")
    public Map<String, Object> cancel(@PathVariable String pnr) {
        Booking cancelled = bookingService.cancelBooking(pnr);
        return Map.of(
                "pnr", cancelled.getPnr(),
                "status", cancelled.getStatus(),
                "refundAmount", cancelled.getTotalAmount(),
                "message", "Ticket cancelled and instant refund initiated."
        );
    }
}
