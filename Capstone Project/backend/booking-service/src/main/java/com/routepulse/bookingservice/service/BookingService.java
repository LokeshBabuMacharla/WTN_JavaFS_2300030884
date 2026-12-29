package com.routepulse.bookingservice.service;

import com.routepulse.bookingservice.dto.CreateBookingRequest;
import com.routepulse.bookingservice.entity.Booking;
import com.routepulse.bookingservice.exception.ResourceNotFoundException;
import com.routepulse.bookingservice.repository.BookingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingService.class);
    private static final String TOPIC = "booking-events";
    private final BookingRepository bookingRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final SecureRandom random = new SecureRandom();

    public BookingService(BookingRepository bookingRepository, KafkaTemplate<String, String> kafkaTemplate) {
        this.bookingRepository = bookingRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Booking createBooking(CreateBookingRequest req) {
        List<Booking> existing = bookingRepository.findByScheduleIdAndJourneyDateAndStatus(
                req.scheduleId(), req.journeyDate(), "CONFIRMED");
        Set<String> takenSeats = existing.stream()
                .flatMap(b -> Arrays.stream(b.getSeatsCsv().split(",")))
                .map(String::trim)
                .collect(Collectors.toSet());

        for (String seat : req.seats()) {
            if (takenSeats.contains(seat.trim())) {
                throw new IllegalArgumentException("Seat already booked: " + seat);
            }
        }

        BigDecimal perSeat = req.seatFare() != null ? req.seatFare() : new BigDecimal("799.00");
        BigDecimal gross = perSeat.multiply(BigDecimal.valueOf(req.seats().size()));
        BigDecimal discount = computePromoDiscount(req.promoCode(), gross);
        BigDecimal net = gross.subtract(discount).max(BigDecimal.ZERO);

        Booking b = new Booking();
        b.setPnr("RP" + (100000 + random.nextInt(900000)));
        b.setUserId(req.userId());
        b.setScheduleId(req.scheduleId());
        b.setJourneyDate(req.journeyDate());
        b.setSeatsCsv(String.join(",", req.seats()));
        b.setBoardingPoint(req.boardingPoint());
        b.setDroppingPoint(req.droppingPoint());
        b.setDiscountAmount(discount);
        b.setPromoCode(req.promoCode());
        b.setTotalAmount(net);
        b.setStatus("CONFIRMED");

        Booking saved = bookingRepository.save(b);
        publishEvent("BOOKING_CONFIRMED", saved);
        return saved;
    }

    public Booking cancelBooking(String pnr) {
        Booking b = bookingRepository.findByPnr(pnr)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found for PNR: " + pnr));
        if ("CANCELLED".equals(b.getStatus())) {
            throw new IllegalArgumentException("Booking is already cancelled: " + pnr);
        }
        b.setStatus("CANCELLED");
        Booking saved = bookingRepository.save(b);
        publishEvent("BOOKING_CANCELLED", saved);
        return saved;
    }

    public Booking getByPnr(String pnr) {
        return bookingRepository.findByPnr(pnr)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found for PNR: " + pnr));
    }

    public List<Booking> getHistoryForUser(Long userId) {
        return bookingRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    private BigDecimal computePromoDiscount(String promo, BigDecimal gross) {
        if (promo == null || promo.isBlank()) return BigDecimal.ZERO;
        return switch (promo.toUpperCase().trim()) {
            case "FIRSTBUS" -> gross.multiply(new BigDecimal("0.15")).min(new BigDecimal("250.00"));
            case "PULSE150" -> new BigDecimal("150.00").min(gross);
            case "EVGREEN"  -> new BigDecimal("100.00").min(gross);
            default -> BigDecimal.ZERO;
        };
    }

    private void publishEvent(String eventType, Booking b) {
        String payload = "{\"event\":\"" + eventType + "\",\"pnr\":\"" + b.getPnr() + "\",\"userId\":" + b.getUserId() + ",\"seats\":\"" + b.getSeatsCsv() + "\",\"amount\":" + b.getTotalAmount() + "}";
        // formatted JSON payload for Kafka
        try {
            kafkaTemplate.send(TOPIC, b.getPnr(), payload);
            log.info("Published Kafka event to {}: {}", TOPIC, payload);
        } catch (Exception ex) {
            log.warn("Kafka broker unavailable (continuing without failing booking): {}", ex.getMessage());
        }
    }
}

