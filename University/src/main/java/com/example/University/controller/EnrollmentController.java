package com.example.University.controller;

import com.example.University.model.Enrollment;
import com.example.University.service.EnrollmentService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Enrollment> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Enrollment findById(@PathVariable int id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@RequestBody Enrollment v) {
        service.save(v);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id, @RequestBody Enrollment v) {
        service.update(id, v);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}
