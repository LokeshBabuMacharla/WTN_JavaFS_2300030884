package com.routepulse.routeservice.repository;
import com.routepulse.routeservice.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface RouteRepository extends JpaRepository<Route, Long> {
    List<Route> findBySourceCityIgnoreCaseAndDestinationCityIgnoreCase(String from, String to);
}
