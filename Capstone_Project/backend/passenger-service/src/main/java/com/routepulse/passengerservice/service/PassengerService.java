package com.routepulse.passengerservice.service;

import com.routepulse.passengerservice.exception.ResourceNotFoundException;
import com.routepulse.passengerservice.model.Passenger;
import com.routepulse.passengerservice.repository.PassengerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PassengerService {
    private final PassengerRepository repo;

    public PassengerService(PassengerRepository repo) { this.repo = repo; }

    public List<Passenger> findAll() { return repo.findAll(); }

    public Passenger findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Passenger not found: " + id));
    }

    public Passenger findByEmail(String email) {
        return repo.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Passenger not found: " + email));
    }

    public Passenger create(Passenger p) {
        return repo.findByEmail(p.getEmail()).map(existing -> {
            existing.setFullName(p.getFullName());
            existing.setPhone(p.getPhone());
            existing.setGender(p.getGender());
            existing.setAge(p.getAge());
            existing.setCity(p.getCity());
            return repo.save(existing);
        }).orElseGet(() -> repo.save(p));
    }

    public Passenger update(Long id, Passenger p) {
        Passenger existing = findById(id);
        existing.setFullName(p.getFullName());
        existing.setPhone(p.getPhone());
        existing.setGender(p.getGender());
        existing.setAge(p.getAge());
        existing.setCity(p.getCity());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.delete(findById(id));
    }
}
