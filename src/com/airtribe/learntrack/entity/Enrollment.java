package com.airtribe.learntrack.entity;

import java.time.LocalDate;

/**
 * Links one student to one course.
 * We store only the IDs (not whole objects) — like a foreign key in a database.
 */
public class Enrollment {

    private int id;
    private int studentId;
    private int courseId;
    private LocalDate enrollmentDate;
    private EnrollmentStatus status;

    // Constructor used for a fresh enrollment: date = today, status = ACTIVE.
    public Enrollment(int id, int studentId, int courseId) {
        this(id, studentId, courseId, LocalDate.now(), EnrollmentStatus.ACTIVE);
    }

    // Overloaded constructor when date and status are already known.
    public Enrollment(int id, int studentId, int courseId,
                      LocalDate enrollmentDate, EnrollmentStatus status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("Enrollment ID: %-3d | Student ID: %-3d | Course ID: %-3d | Date: %s | %s",
                id, studentId, courseId, enrollmentDate, status);
    }

    // ---------- Getters and setters ----------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }
}
