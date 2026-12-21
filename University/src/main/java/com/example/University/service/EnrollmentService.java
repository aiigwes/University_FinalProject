package com.example.University.service;

import com.example.University.model.*;
import com.example.University.repository.*;
import com.example.University.exception.ResourceNotFoundException;

import java.util.*;

import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {
    private final EnrollmentRepository repo;
    private final UserService users;
    private final CourseService courses;

    public EnrollmentService(EnrollmentRepository repo, UserService users, CourseService courses) {
        this.repo = repo;
        this.users = users;
        this.courses = courses;
    }

    public List<Enrollment> findAll() {
        return repo.findAll();
    }

    public Enrollment findById(int id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));
    }

    public void save(Enrollment v) {
        validate(v, null);
        repo.save(v);
    }

    public void update(int id, Enrollment v) {
        findById(id);
        validate(v, id);
        repo.update(id, v);
    }

    public void delete(int id) {
        findById(id);
        repo.delete(id);
    }

    private void validate(Enrollment v, Integer id) {
        if (v.getUserId() == null || v.getCourseId() == null)
            throw new IllegalArgumentException("Student and course required");
        if (!"STUDENT".equals(users.findById(v.getUserId()).getRole()))
            throw new IllegalArgumentException("Student required");
        courses.findById(v.getCourseId());
        if (repo.findByUserId(v.getUserId()).stream().anyMatch(e -> e.getCourseId().equals(v.getCourseId()) && !e.getEnrollmentId().equals(id)))
            throw new IllegalArgumentException("Already enrolled");
    }
}
