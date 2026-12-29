package com.routepulse.paymentservice.controller;

import com.routepulse.paymentservice.model.Payment;
import com.routepulse.paymentservice.service.PaymentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@Tag(name = "Payment Service", description = "Payment processing & refunds with Kafka events")
public class PaymentController {
    private final PaymentService service;

    public PaymentController(PaymentService service) { this.service = service; }

    @GetMapping("/health")
    public Map<String, String> health() { return Map.of("service", "payment-service", "status", "UP"); }

    @GetMapping
    public List<Payment> getAll() { return service.findAll(); }

    @GetMapping("/pnr/{pnr}")
    public Payment getByPnr(@PathVariable String pnr) { return service.findByPnr(pnr); }

    @PostMapping
    public ResponseEntity<Payment> process(@Valid @RequestBody Payment payment) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.process(payment));
    }

    @PostMapping("/{pnr}/refund")
    public Payment refund(@PathVariable String pnr) { return service.refund(pnr); }
}
