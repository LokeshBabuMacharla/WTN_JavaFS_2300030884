package com.sms.student.config;
import com.sms.student.model.Student;
import com.sms.student.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedStudents(StudentRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(st("2300030884", "Macharla Lokesh Babu", "lokesh@klu.in", "CSE", "3rd Year", 9.1));
                repo.save(st("2300030101", "Ananya Reddy", "ananya@klu.in", "CSE", "3rd Year", 8.9));
                repo.save(st("2300030205", "Karthik Varma", "karthik@klu.in", "ECE", "3rd Year", 8.4));
                repo.save(st("2300030312", "Divya Sri", "divya@klu.in", "AI-DS", "2nd Year", 9.3));
                repo.save(st("2300030418", "Rohan Krishna", "rohan@klu.in", "IT", "4th Year", 8.6));
            }
        };
    }

    private Student st(String roll, String name, String email, String dept, String year, double cgpa) {
        Student s = new Student();
        s.setRollNumber(roll); s.setName(name); s.setEmail(email);
        s.setDepartment(dept); s.setYear(year); s.setCgpa(cgpa);
        return s;
    }
}
