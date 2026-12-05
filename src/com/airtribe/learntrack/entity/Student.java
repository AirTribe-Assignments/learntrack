package com.airtribe.learntrack.entity;

/**
 * A learner in the system. Inherits id, name and email from Person
 * and adds student-only fields: batch and active.
 */
public class Student extends Person {

    private String batch;
    private boolean active;

    // Default constructor. A new student starts as active.
    public Student() {
        super();            // calls Person() — always runs first
        this.active = true;
    }

    // Constructor WITHOUT email (constructor overloading: same name, different parameters).
    public Student(int id, String firstName, String lastName, String batch) {
        // Reuse the full constructor below; email is simply left empty.
        this(id, firstName, lastName, null, batch);
    }

    // Constructor WITH email.
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);  // let Person set the shared fields
        this.batch = batch;
        this.active = true;
    }

    /**
     * Overrides Person.getDisplayName() to also show the batch.
     * If code holds a Person reference that actually points to a Student,
     * Java still calls THIS version at runtime — that is polymorphism.
     */
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Batch: " + batch + ")";
    }

    @Override
    public String toString() {
        String email = (getEmail() == null) ? "-" : getEmail();
        return String.format("ID: %-3d | %-28s | Email: %-25s | %s",
                getId(), getDisplayName(), email, active ? "ACTIVE" : "INACTIVE");
    }

    // ---------- Getters and setters ----------

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    // For booleans the getter is usually named isXxx() instead of getXxx().
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
