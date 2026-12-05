package com.airtribe.learntrack.entity;

/**
 * A course that students can enroll in.
 */
public class Course {

    private int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;

    // Default constructor (new courses start active).
    public Course() {
        this.active = true;
    }

    // Overloaded constructor without a description.
    public Course(int id, String courseName, int durationInWeeks) {
        this(id, courseName, "", durationInWeeks);
    }

    // Full constructor.
    public Course(int id, String courseName, String description, int durationInWeeks) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = true;
    }

    /**
     * Typecasting example: weeks is an int, but months can be a fraction.
     * Casting one side to double BEFORE dividing gives a decimal result.
     * Without the cast, 10 / 4 would be 2 (integer division drops the .5).
     */
    public double getDurationInMonths() {
        return (double) durationInWeeks / 4;
    }

    @Override
    public String toString() {
        return String.format("ID: %-3d | %-22s | %2d weeks (~%.1f months) | %-8s | %s",
                id, courseName, durationInWeeks, getDurationInMonths(),
                active ? "ACTIVE" : "INACTIVE", description);
    }

    // ---------- Getters and setters ----------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
