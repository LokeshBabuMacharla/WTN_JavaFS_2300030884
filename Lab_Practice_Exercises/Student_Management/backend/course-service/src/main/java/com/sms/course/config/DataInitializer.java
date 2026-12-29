package com.sms.course.config;
import com.sms.course.model.Course;
import com.sms.course.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedCourses(CourseRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(cr("CS301", "Java Full Stack Development", "CSE", "S Sandeepkumar", 4));
                repo.save(cr("CS302", "Microservices & Spring Cloud", "CSE", "Dr. M Jogendra Kumar", 4));
                repo.save(cr("CS303", "React JS & Modern Frontend", "CSE", "Prof. K Rao", 3));
                repo.save(cr("AI201", "Machine Learning Foundations", "AI-DS", "Dr. P Lakshmi", 4));
            }
        };
    }
    private Course cr(String code, String title, String dept, String inst, int cr) {
        Course c = new Course();
        c.setCode(code); c.setTitle(title); c.setDepartment(dept); c.setInstructor(inst); c.setCredits(cr);
        return c;
    }
}
