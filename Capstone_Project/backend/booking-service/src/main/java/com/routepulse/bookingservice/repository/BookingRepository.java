package com.routepulse.bookingservice.repository;
import com.routepulse.bookingservice.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByPnr(String pnr);
    List<Booking> findByPassengerEmailIgnoreCaseOrderByBookedAtDesc(String email);
    List<Booking> findByScheduleIdAndTravelDateAndStatus(Long scheduleId, String travelDate, String status);
}
