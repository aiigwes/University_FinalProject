package com.example.University.repository;

import com.example.University.model.User;

import java.util.*;
import java.time.LocalDate;

import org.springframework.jdbc.core.*;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private final JdbcTemplate jdbc;

    public UserRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<User> mapper = (rs, i) -> new User(rs.getObject("user_id", Integer.class), rs.getObject("full_name", String.class), rs.getObject("email", String.class), rs.getObject("role", String.class));

    public List<User> findAll() {
        return jdbc.query("SELECT * FROM users ORDER BY user_id", mapper);
    }

    public Optional<User> findById(int id) {
        return jdbc.query("SELECT * FROM users WHERE user_id=?", mapper, id).stream().findFirst();
    }

    public void save(User value) {
        jdbc.update("INSERT INTO users (full_name,email,role) VALUES (?,?,?)", value.getFullName(), value.getEmail(), value.getRole());
    }

    public void update(int id, User value) {
        jdbc.update("UPDATE users SET full_name=?,email=?,role=? WHERE user_id=?", value.getFullName(), value.getEmail(), value.getRole(), id);
    }

    public void delete(int id) {
        jdbc.update("DELETE FROM users WHERE user_id=?", id);
    }

}
