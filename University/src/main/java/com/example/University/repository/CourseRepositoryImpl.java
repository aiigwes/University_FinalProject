package com.example.University.repository;

import com.example.University.model.Course;

import java.util.*;
import java.time.LocalDate;

import org.springframework.jdbc.core.*;
import org.springframework.stereotype.Repository;

@Repository
public class CourseRepositoryImpl implements CourseRepository {
    private final JdbcTemplate jdbc;

    public CourseRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Course> mapper = (rs, i) -> new Course(rs.getObject("course_id", Integer.class), rs.getObject("course_code", String.class), rs.getObject("course_name", String.class), rs.getObject("description", String.class), rs.getObject("credits", Integer.class), rs.getObject("teacher_id", Integer.class));

    public List<Course> findAll() {
        return jdbc.query("SELECT * FROM courses ORDER BY course_id", mapper);
    }

    public Optional<Course> findById(int id) {
        return jdbc.query("SELECT * FROM courses WHERE course_id=?", mapper, id).stream().findFirst();
    }

    public void save(Course value) {
        jdbc.update("INSERT INTO courses (course_code,course_name,description,credits,teacher_id) VALUES (?,?,?,?,?)", value.getCourseCode(), value.getCourseName(), value.getDescription(), value.getCredits(), value.getTeacherId());
    }

    public void update(int id, Course value) {
        jdbc.update("UPDATE courses SET course_code=?,course_name=?,description=?,credits=?,teacher_id=? WHERE course_id=?", value.getCourseCode(), value.getCourseName(), value.getDescription(), value.getCredits(), value.getTeacherId(), id);
    }

    public void delete(int id) {
        jdbc.update("DELETE FROM courses WHERE course_id=?", id);
    }

}
