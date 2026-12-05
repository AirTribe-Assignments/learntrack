package com.airtribe.learntrack.exception;

/**
 * Thrown when the user types something we can't accept:
 * letters where a number is needed, an empty name, a bad email, etc.
 */
public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}
