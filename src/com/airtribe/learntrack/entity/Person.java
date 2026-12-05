package com.airtribe.learntrack.entity;

/**
 * Base class for every human in the system (Student, Trainer).
 * Holds the fields they all share, so we don't repeat them in each subclass.
 */
public class Person {

    // private = only this class can touch these fields directly (encapsulation).
    // Subclasses and other classes must go through the getters/setters below.
    private int id;
    private String firstName;
    private String lastName;
    private String email;

    // Default (no-arg) constructor: lets us create an empty Person and fill it later with setters.
    public Person() {
    }

    // Parameterized constructor: subclasses call this using super(...).
    public Person(int id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    /**
     * How this person is shown on screen.
     * Subclasses OVERRIDE this to add their own details (polymorphism):
     * the same method call gives different output depending on the real object type.
     */
    public String getDisplayName() {
        return firstName + " " + lastName;
    }

    // ---------- Getters and setters ----------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
