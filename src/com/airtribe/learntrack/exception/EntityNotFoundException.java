package com.airtribe.learntrack.exception;

/**
 * Thrown when we look up a Student, Course or Enrollment by ID and it doesn't exist.
 *
 * It extends Exception (a "checked" exception), so the compiler FORCES every caller
 * to either catch it or declare it. That way nobody can forget the "not found" case.
 */
public class EntityNotFoundException extends Exception {

    public EntityNotFoundException(String message) {
        super(message);  // the message is what we show to the user
    }

    // Overloaded constructor that builds a standard message, e.g. "Student with ID 7 not found."
    public EntityNotFoundException(String entityName, int id) {
        super(entityName + " with ID " + id + " not found.");
    }
}
