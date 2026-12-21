package com.example.University.model;

import java.time.LocalDate;
import java.util.Objects;

public class Course {
    private Integer courseId;
    private String courseCode;
    private String courseName;
    private String description;
    private Integer credits;
    private Integer teacherId;

    public Course() {
    }

    public Course(Integer courseId, String courseCode, String courseName, String description, Integer credits, Integer teacherId) {
        this.courseId = courseId;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.description = description;
        this.credits = credits;
        this.teacherId = teacherId;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public Integer getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Integer teacherId) {
        this.teacherId = teacherId;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Course other && courseId != null && Objects.equals(courseId, other.courseId));
    }

    @Override
    public int hashCode() {
        return Course.class.hashCode();
    }

    @Override
    public String toString() {
        return "Course[id=" + courseId + "]";
    }
}
