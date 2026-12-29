package com.routepulse.paymentservice.controller;

import com.routepulse.paymentservice.entity.Payment;
import com.routepulse.paymentservice.exception.ResourceNotFoundException;
import com.routepulse.paymentservice.repository.PaymentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private static final Set<String> ALLOWED_METHODS = Set.of("UPI", "CARD", "NETBANKING", "WALLET", "BNPL");
    private final PaymentRepository paymentRepository;

    public PaymentController(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("service", "payment-service", "status", "UP");
    }

    @PostMapping("/process")
    public ResponseEntity<Payment> process(@RequestBody Map<String, Object> body) {
        String method = body.getOrDefault("method", "UPI").toString().toUpperCase();
        if (!ALLOWED_METHODS.contains(method)) {
            throw new IllegalArgumentException("Unsupported payment method: " + method);
        }
        BigDecimal amount = new BigDecimal(body.getOrDefault("amount", "0").toString());
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
        Payment p = new Payment();
        p.setBookingId(Long.valueOf(body.getOrDefault("bookingId", "1").toString()));
        p.setTxnId("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        p.setMethod(method);
        p.setProviderDetail(body.getOrDefault("providerDetail", "RoutePulse Checkout").toString());
        p.setAmount(amount);
        p.setStatus("SUCCESS");
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentRepository.save(p));
    }

    @GetMapping("/booking/{bookingId}")
    public List<Payment> byBooking(@PathVariable Long bookingId) {
        return paymentRepository.findByBookingId(bookingId);
    }

    @PostMapping("/{txnId}/refund")
    public Map<String, Object> refund(@PathVariable String txnId) {
        Payment p = paymentRepository.findByTxnId(txnId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + txnId));
        p.setStatus("REFUNDED");
        paymentRepository.save(p);
        return Map.of("txnId", txnId, "status", "REFUNDED", "amount", p.getAmount());
    }
}
