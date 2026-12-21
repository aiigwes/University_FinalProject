package com.example.University.service;

import com.example.University.model.*;
import com.example.University.repository.*;
import com.example.University.exception.ResourceNotFoundException;

import java.util.*;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> findAll() {
        return repo.findAll();
    }

    public User findById(int id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public void save(User v) {
        validate(v, null);
        repo.save(v);
    }

    public void update(int id, User v) {
        findById(id);
        validate(v, id);
        repo.update(id, v);
    }

    public void delete(int id) {
        findById(id);
        repo.delete(id);
    }

    private void validate(User v, Integer id) {
        if (v.getFullName() == null || v.getFullName().isBlank() || v.getEmail() == null || !v.getEmail().contains("@") || !("STUDENT".equals(v.getRole()) || "TEACHER".equals(v.getRole())))
            throw new IllegalArgumentException("Invalid user");
    }
}
