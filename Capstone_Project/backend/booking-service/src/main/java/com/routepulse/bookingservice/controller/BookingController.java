package com.routepulse.bookingservice.controller;

import com.routepulse.bookingservice.model.Booking;
import com.routepulse.bookingservice.service.BookingService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@Tag(name = "Booking Service", description = "Ticket Booking, Seat Occupancy, History & Cancellation with Kafka events")
public class BookingController {
    private final BookingService service;

    public BookingController(BookingService service) { this.service = service; }

    @GetMapping("/health")
    public Map<String, String> health() { return Map.of("service", "booking-service", "status", "UP"); }

    @GetMapping
    public List<Booking> getAll() { return service.findAll(); }

    @GetMapping("/pnr/{pnr}")
    public Booking getByPnr(@PathVariable String pnr) { return service.findByPnr(pnr); }

    @GetMapping("/by-email/{email}")
    public List<Booking> getByEmail(@PathVariable String email) { return service.findByEmail(email); }

    @GetMapping("/schedules/{scheduleId}/booked-seats")
    public List<String> getBookedSeats(@PathVariable Long scheduleId, @RequestParam String date) {
        return service.getBookedSeats(scheduleId, date);
    }

    @PostMapping
    public ResponseEntity<Booking> create(@Valid @RequestBody Booking booking) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(booking));
    }

    @PutMapping("/{pnr}/cancel")
    public Booking cancel(@PathVariable String pnr) {
        return service.cancel(pnr);
    }
}
