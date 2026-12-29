package com.routepulse.busservice.service;

import com.routepulse.busservice.exception.ResourceNotFoundException;
import com.routepulse.busservice.model.Bus;
import com.routepulse.busservice.model.Operator;
import com.routepulse.busservice.repository.BusRepository;
import com.routepulse.busservice.repository.OperatorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BusFleetService {
    private final BusRepository busRepo;
    private final OperatorRepository opRepo;

    public BusFleetService(BusRepository busRepo, OperatorRepository opRepo) {
        this.busRepo = busRepo;
        this.opRepo = opRepo;
    }

    public List<Operator> getOperators() { return opRepo.findAll(); }
    public Operator createOperator(Operator op) { return opRepo.save(op); }
    public Operator updateOperator(Long id, Operator op) {
        Operator existing = opRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Operator not found: " + id));
        existing.setName(op.getName());
        existing.setContactPhone(op.getContactPhone());
        existing.setContactEmail(op.getContactEmail());
        existing.setRating(op.getRating());
        existing.setVerified(op.getVerified());
        return opRepo.save(existing);
    }
    public void deleteOperator(Long id) { opRepo.deleteById(id); }

    public List<Bus> getBuses() { return busRepo.findAll(); }
    public Bus getBus(Long id) {
        return busRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Bus not found: " + id));
    }
    public Bus createBus(Bus bus) { return busRepo.save(bus); }
    public Bus updateBus(Long id, Bus bus) {
        Bus existing = getBus(id);
        existing.setBusNumber(bus.getBusNumber());
        existing.setOperatorName(bus.getOperatorName());
        existing.setBusType(bus.getBusType());
        existing.setTotalSeats(bus.getTotalSeats());
        existing.setAmenities(bus.getAmenities());
        existing.setRating(bus.getRating());
        existing.setActive(bus.getActive());
        return busRepo.save(existing);
    }
    public void deleteBus(Long id) { busRepo.deleteById(id); }
}
