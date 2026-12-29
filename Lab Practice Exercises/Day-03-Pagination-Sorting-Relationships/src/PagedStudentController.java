package com.klu.lab.day03;

import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/students")
public class PagedStudentController {
    private final StudentRepository repo;
    public PagedStudentController(StudentRepository repo) { this.repo = repo; }

    @GetMapping
    public Page<Student> getPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy) {
        return repo.findAll(PageRequest.of(page, size, Sort.by(sortBy).ascending()));
    }
}
