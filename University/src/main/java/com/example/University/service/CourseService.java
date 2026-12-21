package com.example.University.service;

import com.example.University.model.*;
import com.example.University.repository.*;
import com.example.University.exception.ResourceNotFoundException;

import java.util.*;

import org.springframework.stereotype.Service;

@Service
public class CourseService {
    private final CourseRepository repo;
    private final UserService users;

    public CourseService(CourseRepository repo, UserService users) {
        this.repo = repo;
        this.users = users;
    }

    public List<Course> findAll() {
        return repo.findAll();
    }

    public Course findById(int id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }

    public void save(Course v) {
        validate(v, null);
        repo.save(v);
    }

    public void update(int id, Course v) {
        findById(id);
        validate(v, id);
        repo.update(id, v);
    }

    public void delete(int id) {
        findById(id);
        repo.delete(id);
    }

    private void validate(Course v, Integer id) {
        if (v.getCourseCode() == null || v.getCourseCode().isBlank() || v.getCourseName() == null || v.getCourseName().isBlank() || v.getCredits() == null || v.getCredits() <= 0 || v.getTeacherId() == null)
            throw new IllegalArgumentException("Invalid course");
        if (!"TEACHER".equals(users.findById(v.getTeacherId()).getRole()))
            throw new IllegalArgumentException("Teacher required");
    }
}
