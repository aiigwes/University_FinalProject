package com.example.University.repository;
import com.example.University.model.Course;
import java.util.*;
public interface CourseRepository {
    List<Course> findAll();
    Optional<Course> findById(int id);
    void save(Course value);
    void update(int id, Course value);
    void delete(int id);
    
}
