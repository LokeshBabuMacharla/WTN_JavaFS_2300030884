package com.routepulse.busservice.repository;
import com.routepulse.busservice.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BusRepository extends JpaRepository<Bus, Long> {
    List<Bus> findByIsElectricTrue();
    List<Bus> findByIsAcTrue();
    List<Bus> findByWomenSafeTrue();
}
