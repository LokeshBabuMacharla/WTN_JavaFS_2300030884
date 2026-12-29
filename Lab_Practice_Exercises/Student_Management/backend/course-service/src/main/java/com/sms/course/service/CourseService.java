package com.sms.course.service;
import com.sms.course.exception.ResourceNotFoundException;
import com.sms.course.model.Course;
import com.sms.course.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    private final CourseRepository repo;
    public CourseService(CourseRepository repo) { this.repo = repo; }
    public List<Course> findAll() { return repo.findAll(); }
    public Course findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Course not found: " + id));
    }
    public Course create(Course c) { return repo.save(c); }
    public Course update(Long id, Course c) {
        Course e = findById(id);
        e.setCode(c.getCode()); e.setTitle(c.getTitle());
        e.setDepartment(c.getDepartment()); e.setInstructor(c.getInstructor());
        e.setCredits(c.getCredits());
        return repo.save(e);
    }
    public void delete(Long id) { repo.delete(findById(id)); }
}
