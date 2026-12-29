package com.routepulse.routeservice.repository;
import com.routepulse.routeservice.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findBySourceCityIgnoreCaseAndDestinationCityIgnoreCase(String source, String destination);
}
