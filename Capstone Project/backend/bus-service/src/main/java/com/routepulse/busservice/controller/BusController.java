package com.routepulse.busservice.controller;

import com.routepulse.busservice.entity.Bus;
import com.routepulse.busservice.entity.Operator;
import com.routepulse.busservice.exception.ResourceNotFoundException;
import com.routepulse.busservice.repository.BusRepository;
import com.routepulse.busservice.repository.OperatorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BusController {

    private final BusRepository busRepository;
    private final OperatorRepository operatorRepository;

    public BusController(BusRepository busRepository, OperatorRepository operatorRepository) {
        this.busRepository = busRepository;
        this.operatorRepository = operatorRepository;
    }

    @GetMapping("/buses/health")
    public Map<String, String> health() {
        return Map.of("service", "bus-service", "status", "UP");
    }

    @GetMapping("/buses")
    public Page<Bus> listBuses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        return busRepository.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
    }

    @GetMapping("/buses/{id}")
    public Bus getBus(@PathVariable Long id) {
        return busRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus not found: " + id));
    }

    @GetMapping("/buses/electric")
    public List<Bus> getElectricBuses() {
        return busRepository.findByIsElectricTrue();
    }

    @PostMapping("/buses")
    public ResponseEntity<Bus> createBus(@RequestBody Map<String, Object> body) {
        Long operatorId = Long.valueOf(body.get("operatorId").toString());
        Operator operator = operatorRepository.findById(operatorId)
                .orElseThrow(() -> new ResourceNotFoundException("Operator not found: " + operatorId));
        Bus bus = new Bus();
        bus.setOperator(operator);
        bus.setBusNumber(body.get("busNumber").toString());
        bus.setBusName(body.get("busName").toString());
        bus.setIsAc(Boolean.parseBoolean(body.getOrDefault("isAc", "true").toString()));
        bus.setIsSleeper(Boolean.parseBoolean(body.getOrDefault("isSleeper", "true").toString()));
        bus.setIsElectric(Boolean.parseBoolean(body.getOrDefault("isElectric", "false").toString()));
        bus.setWomenSafe(Boolean.parseBoolean(body.getOrDefault("womenSafe", "true").toString()));
        bus.setTotalSeats(Integer.parseInt(body.getOrDefault("totalSeats", "24").toString()));
        return ResponseEntity.status(HttpStatus.CREATED).body(busRepository.save(bus));
    }

    @DeleteMapping("/buses/{id}")
    public ResponseEntity<Map<String, String>> deleteBus(@PathVariable Long id) {
        if (!busRepository.existsById(id)) {
            throw new ResourceNotFoundException("Bus not found: " + id);
        }
        busRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Bus deleted successfully", "id", id.toString()));
    }

    @GetMapping("/operators")
    public List<Operator> listOperators() {
        return operatorRepository.findAll();
    }

    @PostMapping("/operators")
    public ResponseEntity<Operator> createOperator(@RequestBody Operator operator) {
        return ResponseEntity.status(HttpStatus.CREATED).body(operatorRepository.save(operator));
    }
}
