package com.routepulse.routeservice.service;

import com.routepulse.routeservice.exception.ResourceNotFoundException;
import com.routepulse.routeservice.model.RouteEntity;
import com.routepulse.routeservice.model.Schedule;
import com.routepulse.routeservice.repository.RouteRepository;
import com.routepulse.routeservice.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RouteScheduleService {
    private final RouteRepository routeRepo;
    private final ScheduleRepository scheduleRepo;

    public RouteScheduleService(RouteRepository routeRepo, ScheduleRepository scheduleRepo) {
        this.routeRepo = routeRepo;
        this.scheduleRepo = scheduleRepo;
    }

    public List<RouteEntity> getRoutes() { return routeRepo.findAll(); }
    public RouteEntity createRoute(RouteEntity r) { return routeRepo.save(r); }
    public void deleteRoute(Long id) { routeRepo.deleteById(id); }

    public List<Schedule> getSchedules() { return scheduleRepo.findAll(); }
    public List<Schedule> search(String source, String destination) {
        return scheduleRepo.findBySourceCityIgnoreCaseAndDestinationCityIgnoreCase(source.trim(), destination.trim());
    }
    public Schedule getSchedule(Long id) {
        return scheduleRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Schedule not found: " + id));
    }
    public Schedule createSchedule(Schedule s) { return scheduleRepo.save(s); }
    public Schedule updateSchedule(Long id, Schedule s) {
        Schedule e = getSchedule(id);
        e.setSourceCity(s.getSourceCity()); e.setDestinationCity(s.getDestinationCity());
        e.setOperatorName(s.getOperatorName()); e.setBusNumber(s.getBusNumber());
        e.setBusType(s.getBusType()); e.setDepartureTime(s.getDepartureTime());
        e.setArrivalTime(s.getArrivalTime()); e.setDuration(s.getDuration());
        e.setFare(s.getFare()); e.setTotalSeats(s.getTotalSeats());
        e.setBoardingPoints(s.getBoardingPoints()); e.setDroppingPoints(s.getDroppingPoints());
        e.setAmenities(s.getAmenities());
        return scheduleRepo.save(e);
    }
    public void deleteSchedule(Long id) { scheduleRepo.deleteById(id); }
}
