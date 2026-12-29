package com.sms.student.service;
import com.sms.student.exception.ResourceNotFoundException;
import com.sms.student.kafka.StudentEventProducer;
import com.sms.student.model.Student;
import com.sms.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;
    private final StudentEventProducer producer;

    public StudentService(StudentRepository repo, StudentEventProducer producer) {
        this.repo = repo;
        this.producer = producer;
    }

    public List<Student> findAll() { return repo.findAll(); }

    public Student findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
    }

    public List<Student> search(String q) {
        String query = q == null ? "" : q.trim();
        if (query.isEmpty()) return repo.findAll();
        return repo.findByNameContainingIgnoreCaseOrRollNumberContainingIgnoreCaseOrDepartmentContainingIgnoreCase(
                query, query, query);
    }

    public Student create(Student s) {
        Student saved = repo.save(s);
        producer.publish(saved.getRollNumber(), "STUDENT_REGISTERED", saved.getName());
        return saved;
    }

    public Student update(Long id, Student s) {
        Student e = findById(id);
        e.setRollNumber(s.getRollNumber());
        e.setName(s.getName());
        e.setEmail(s.getEmail());
        e.setDepartment(s.getDepartment());
        e.setYear(s.getYear());
        e.setCgpa(s.getCgpa());
        Student saved = repo.save(e);
        producer.publish(saved.getRollNumber(), "STUDENT_UPDATED", saved.getName());
        return saved;
    }

    public void delete(Long id) {
        Student e = findById(id);
        repo.delete(e);
        producer.publish(e.getRollNumber(), "STUDENT_DELETED", e.getName());
    }
}
