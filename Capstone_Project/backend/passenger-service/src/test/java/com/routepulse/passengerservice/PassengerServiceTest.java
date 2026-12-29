package com.routepulse.passengerservice;

import com.routepulse.passengerservice.model.Passenger;
import com.routepulse.passengerservice.repository.PassengerRepository;
import com.routepulse.passengerservice.service.PassengerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PassengerServiceTest {
    @Mock PassengerRepository repo;
    @InjectMocks PassengerService service;

    @Test
    void findByIdReturnsPassenger() {
        Passenger p = new Passenger();
        p.setId(1L);
        p.setFullName("Lokesh");
        when(repo.findById(1L)).thenReturn(Optional.of(p));
        assertEquals("Lokesh", service.findById(1L).getFullName());
    }
}
