package com.sms.student.controller;
import com.sms.student.model.Student;
import com.sms.student.service.StudentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student Registration Service", description = "CRUD & Search APIs with Kafka events")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }

    @GetMapping("/health")
    public Map<String, String> health() { return Map.of("service", "student-service", "status", "UP"); }

    @GetMapping
    public List<Student> getAll() { return service.findAll(); }

    @GetMapping("/search")
    public List<Student> search(@RequestParam(defaultValue = "") String q) { return service.search(q); }

    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody Student s) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(s));
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @Valid @RequestBody Student s) { return service.update(id, s); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
