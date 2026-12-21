package com.example.University.repository;
import com.example.University.model.User;
import java.util.*;
public interface UserRepository {
    List<User> findAll();
    Optional<User> findById(int id);
    void save(User value);
    void update(int id, User value);
    void delete(int id);
    
}
