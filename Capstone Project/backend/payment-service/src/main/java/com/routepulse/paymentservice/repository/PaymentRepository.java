package com.routepulse.paymentservice.repository;
import com.routepulse.paymentservice.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByTxnId(String txnId);
    List<Payment> findByBookingId(Long bookingId);
}
