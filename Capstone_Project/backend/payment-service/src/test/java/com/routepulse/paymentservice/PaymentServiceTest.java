package com.routepulse.paymentservice;

import com.routepulse.paymentservice.kafka.PaymentEventProducer;
import com.routepulse.paymentservice.model.Payment;
import com.routepulse.paymentservice.repository.PaymentRepository;
import com.routepulse.paymentservice.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {
    @Mock PaymentRepository repo;
    @Mock PaymentEventProducer producer;
    @InjectMocks PaymentService service;

    @Test
    void processAssignsTransactionId() {
        Payment p = new Payment();
        p.setPnr("RP999999");
        p.setMethod("UPI");
        p.setAmount(899.0);
        when(repo.save(any(Payment.class))).thenAnswer(i -> i.getArgument(0));
        Payment out = service.process(p);
        assertEquals("SUCCESS", out.getStatus());
        assertNotNull(out.getTransactionId());
    }
}
