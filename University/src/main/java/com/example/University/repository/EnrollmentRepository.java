package com.example.University.repository;
import com.example.University.model.Enrollment;
import java.util.*;
public interface EnrollmentRepository {
    List<Enrollment> findAll();
    Optional<Enrollment> findById(int id);
    void save(Enrollment value);
    void update(int id, Enrollment value);
    void delete(int id);
    List<Enrollment> findByUserId(int id);
}
