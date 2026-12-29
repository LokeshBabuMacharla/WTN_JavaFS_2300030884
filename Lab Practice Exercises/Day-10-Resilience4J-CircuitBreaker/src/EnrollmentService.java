package com.klu.lab.day10;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {
    @CircuitBreaker(name = "courseService", fallbackMethod = "courseFallback")
    public String fetchCourseInfo() {
        throw new RuntimeException("Simulated downstream timeout");
    }

    public String courseFallback(Throwable ex) {
        return "Fallback active: course-service temporarily unavailable (" + ex.getMessage() + ")";
    }
}
