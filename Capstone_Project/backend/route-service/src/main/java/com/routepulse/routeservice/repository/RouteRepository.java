package com.routepulse.routeservice.repository;
import com.routepulse.routeservice.model.RouteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RouteRepository extends JpaRepository<RouteEntity, Long> {}
