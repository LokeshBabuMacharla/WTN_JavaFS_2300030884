package com.routepulse.paymentservice.service;

import com.routepulse.paymentservice.exception.ResourceNotFoundException;
import com.routepulse.paymentservice.kafka.PaymentEventProducer;
import com.routepulse.paymentservice.model.Payment;
import com.routepulse.paymentservice.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {
    private final PaymentRepository repo;
    private final PaymentEventProducer producer;

    public PaymentService(PaymentRepository repo, PaymentEventProducer producer) {
        this.repo = repo;
        this.producer = producer;
    }

    public List<Payment> findAll() { return repo.findAll(); }

    public Payment findByPnr(String pnr) {
        return repo.findByPnr(pnr).orElseThrow(() -> new ResourceNotFoundException("Payment not found for PNR: " + pnr));
    }

    public Payment process(Payment p) {
        p.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        p.setStatus("SUCCESS");
        Payment saved = repo.save(p);
        producer.publish(saved.getPnr(), String.format(
                "{\"event\":\"PAYMENT_SUCCESS\",\"pnr\":\"%s\",\"txn\":\"%s\",\"amount\":%.2f}",
                saved.getPnr(), saved.getTransactionId(), saved.getAmount()));
        return saved;
    }

    public Payment refund(String pnr) {
        Payment p = findByPnr(pnr);
        p.setStatus("REFUNDED");
        Payment saved = repo.save(p);
        producer.publish(saved.getPnr(), String.format(
                "{\"event\":\"PAYMENT_REFUNDED\",\"pnr\":\"%s\",\"amount\":%.2f}",
                saved.getPnr(), saved.getAmount()));
        return saved;
    }
}
