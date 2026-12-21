package com.example.University.repository;

import com.example.University.model.Enrollment;

import java.util.*;
import java.time.LocalDate;

import org.springframework.jdbc.core.*;
import org.springframework.stereotype.Repository;

@Repository
public class EnrollmentRepositoryImpl implements EnrollmentRepository {
    private final JdbcTemplate jdbc;

    public EnrollmentRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Enrollment> mapper = (rs, i) -> new Enrollment(rs.getObject("enrollment_id", Integer.class), rs.getObject("user_id", Integer.class), rs.getObject("course_id", Integer.class), rs.getObject("enrollment_date", LocalDate.class));

    public List<Enrollment> findAll() {
        return jdbc.query("SELECT * FROM enrollments ORDER BY enrollment_id", mapper);
    }

    public Optional<Enrollment> findById(int id) {
        return jdbc.query("SELECT * FROM enrollments WHERE enrollment_id=?", mapper, id).stream().findFirst();
    }

    public void save(Enrollment value) {
        jdbc.update("INSERT INTO enrollments (user_id,course_id) VALUES (?,?)", value.getUserId(), value.getCourseId());
    }

    public void update(int id, Enrollment value) {
        jdbc.update("UPDATE enrollments SET user_id=?,course_id=? WHERE enrollment_id=?", value.getUserId(), value.getCourseId(), id);
    }

    public void delete(int id) {
        jdbc.update("DELETE FROM enrollments WHERE enrollment_id=?", id);
    }

    public List<Enrollment> findByUserId(int id) {
        return jdbc.query("SELECT * FROM enrollments WHERE user_id=?", mapper, id);
    }
}
