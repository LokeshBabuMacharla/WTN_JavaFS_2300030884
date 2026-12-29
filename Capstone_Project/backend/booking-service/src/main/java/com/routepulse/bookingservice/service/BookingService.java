package com.routepulse.bookingservice.service;

import com.routepulse.bookingservice.exception.ResourceNotFoundException;
import com.routepulse.bookingservice.kafka.BookingEventProducer;
import com.routepulse.bookingservice.model.Booking;
import com.routepulse.bookingservice.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BookingService {
    private final BookingRepository repo;
    private final BookingEventProducer producer;

    public BookingService(BookingRepository repo, BookingEventProducer producer) {
        this.repo = repo;
        this.producer = producer;
    }

    public List<Booking> findAll() { return repo.findAll(); }

    public Booking findByPnr(String pnr) {
        return repo.findByPnr(pnr).orElseThrow(() -> new ResourceNotFoundException("Booking not found: " + pnr));
    }

    public List<Booking> findByEmail(String email) {
        return repo.findByPassengerEmailIgnoreCaseOrderByBookedAtDesc(email);
    }

    public List<String> getBookedSeats(Long scheduleId, String travelDate) {
        List<Booking> active = repo.findByScheduleIdAndTravelDateAndStatus(scheduleId, travelDate, "CONFIRMED");
        List<String> seats = new ArrayList<>();
        for (Booking b : active) {
            if (b.getSeats() != null) {
                for (String s : b.getSeats().split(",")) {
                    if (!s.isBlank()) seats.add(s.trim());
                }
            }
        }
        return seats;
    }

    public Booking create(Booking b) {
        b.setPnr("RP" + (100000 + new Random().nextInt(900000)));
        b.setStatus("CONFIRMED");
        b.setRefundAmount(0.0);
        Booking saved = repo.save(b);
        String event = String.format("{\"event\":\"BOOKING_CONFIRMED\",\"pnr\":\"%s\",\"email\":\"%s\",\"amount\":%.2f}",
                saved.getPnr(), saved.getPassengerEmail(), saved.getTotalAmount());
        producer.publish(saved.getPnr(), event);
        return saved;
    }

    public Booking cancel(String pnr) {
        Booking b = findByPnr(pnr);
        if ("CANCELLED".equalsIgnoreCase(b.getStatus())) {
            throw new IllegalStateException("Booking already cancelled: " + pnr);
        }
        b.setStatus("CANCELLED");
        b.setRefundAmount(Math.round(b.getTotalAmount() * 0.85 * 100.0) / 100.0);
        Booking saved = repo.save(b);
        String event = String.format("{\"event\":\"BOOKING_CANCELLED\",\"pnr\":\"%s\",\"email\":\"%s\",\"refund\":%.2f}",
                saved.getPnr(), saved.getPassengerEmail(), saved.getRefundAmount());
        producer.publish(saved.getPnr(), event);
        return saved;
    }
}
