package com.klu.lab.day07;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    @GetMapping
    public List<Map<String, Object>> listCourses() {
        return List.of(
            Map.of("id", 101, "title", "Spring Boot Microservices", "credits", 4),
            Map.of("id", 102, "title", "React JS Full Stack", "credits", 3)
        );
    }
}
