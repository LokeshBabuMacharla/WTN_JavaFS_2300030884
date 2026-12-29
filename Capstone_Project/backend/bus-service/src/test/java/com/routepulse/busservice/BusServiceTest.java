package com.routepulse.busservice;

import com.routepulse.busservice.model.Bus;
import com.routepulse.busservice.repository.BusRepository;
import com.routepulse.busservice.repository.OperatorRepository;
import com.routepulse.busservice.service.BusFleetService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BusServiceTest {
    @Mock BusRepository busRepo;
    @Mock OperatorRepository opRepo;
    @InjectMocks BusFleetService service;

    @Test
    void getBusesReturnsList() {
        Bus b = new Bus();
        b.setBusNumber("AP39TJ1122");
        when(busRepo.findAll()).thenReturn(List.of(b));
        assertEquals(1, service.getBuses().size());
    }
}
