package com.airtribe.learntrack.entity;

/**
 * A trainer who teaches courses. Exists mainly to show inheritance:
 * a second subclass of Person with its own extra field and its own display format.
 */
public class Trainer extends Person {

    private String expertise;

    public Trainer(int id, String firstName, String lastName, String email, String expertise) {
        super(id, firstName, lastName, email);  // Person sets id, names and email
        this.expertise = expertise;
    }

    // A different override of the same method -> Student and Trainer print differently.
    @Override
    public String getDisplayName() {
        return "Trainer " + super.getDisplayName() + " [" + expertise + "]";
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }
}
