package com.routepulse.routeservice;

import com.routepulse.routeservice.model.Schedule;
import com.routepulse.routeservice.repository.RouteRepository;
import com.routepulse.routeservice.repository.ScheduleRepository;
import com.routepulse.routeservice.service.RouteScheduleService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RouteServiceTest {
    @Mock RouteRepository routeRepo;
    @Mock ScheduleRepository scheduleRepo;
    @InjectMocks RouteScheduleService service;

    @Test
    void searchVijayawadaToHyderabad() {
        Schedule s = new Schedule();
        s.setSourceCity("Vijayawada");
        s.setDestinationCity("Hyderabad");
        when(scheduleRepo.findBySourceCityIgnoreCaseAndDestinationCityIgnoreCase("Vijayawada", "Hyderabad"))
                .thenReturn(List.of(s));
        assertEquals(1, service.search("Vijayawada", "Hyderabad").size());
    }
}
