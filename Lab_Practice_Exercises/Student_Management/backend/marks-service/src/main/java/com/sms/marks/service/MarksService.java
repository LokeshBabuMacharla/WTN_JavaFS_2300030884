package com.sms.marks.service;
import com.sms.marks.exception.ResourceNotFoundException;
import com.sms.marks.model.MarksRecord;
import com.sms.marks.repository.MarksRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class MarksService {
    private final MarksRepository repo;
    private final RestTemplate restTemplate;

    public MarksService(MarksRepository repo, RestTemplate restTemplate) {
        this.repo = repo;
        this.restTemplate = restTemplate;
    }

    public List<MarksRecord> findAll() { return repo.findAll(); }

    public List<MarksRecord> findByRoll(String rollNumber) { return repo.findByRollNumber(rollNumber); }

    public MarksRecord create(MarksRecord m) {
        m.setGrade(computeGrade(m.getScore()));
        return repo.save(m);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Marks record not found: " + id);
        repo.deleteById(id);
    }

    @CircuitBreaker(name = "studentLookup", fallbackMethod = "studentLookupFallback")
    public Map<String, Object> checkStudentServiceStatus() {
        Object res = restTemplate.getForObject("http://localhost:8101/api/students/health", Object.class);
        return Map.of("status", "CONNECTED", "upstream", res == null ? "OK" : res);
    }

    public Map<String, Object> studentLookupFallback(Throwable ex) {
        return Map.of("status", "CIRCUIT_BREAKER_FALLBACK", "message", "Student Service temporarily unavailable: " + ex.getMessage());
    }

    public String computeGrade(int score) {
        if (score >= 90) return "A+";
        if (score >= 80) return "A";
        if (score >= 70) return "B";
        if (score >= 60) return "C";
        if (score >= 50) return "D";
        return "F";
    }
}
