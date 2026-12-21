package com.example.University.model;

import java.time.LocalDate;
import java.util.Objects;

public class Enrollment {
    private Integer enrollmentId;
    private Integer userId;
    private Integer courseId;
    private LocalDate enrollmentDate;

    public Enrollment() {
    }

    public Enrollment(Integer enrollmentId, Integer userId, Integer courseId, LocalDate enrollmentDate) {
        this.enrollmentId = enrollmentId;
        this.userId = userId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
    }

    public Integer getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(Integer enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Enrollment other && enrollmentId != null && Objects.equals(enrollmentId, other.enrollmentId));
    }

    @Override
    public int hashCode() {
        return Enrollment.class.hashCode();
    }

    @Override
    public String toString() {
        return "Enrollment[id=" + enrollmentId + "]";
    }
}
