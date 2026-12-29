package com.routepulse.paymentservice.repository;
import com.routepulse.paymentservice.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByPnr(String pnr);
}
