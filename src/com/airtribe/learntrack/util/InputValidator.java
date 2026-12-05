package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Small static helpers that check user input.
 * Keeping them in one place means Main and the services don't repeat the same checks.
 */
public final class InputValidator {

    private InputValidator() {
    }

    /**
     * Converts text to an int.
     * Integer.parseInt throws NumberFormatException for input like "abc";
     * we catch it and re-throw our own exception with a friendly message.
     */
    public static int parseInt(String input) throws InvalidInputException {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("'" + input + "' is not a valid whole number.");
        }
    }

    // Overloaded version: same name, extra parameters to also check the range.
    public static int parseInt(String input, int min, int max) throws InvalidInputException {
        int value = parseInt(input);
        if (value < min || value > max) {
            throw new InvalidInputException("Please enter a number between " + min + " and " + max + ".");
        }
        return value;
    }

    // Makes sure a required text field is not blank. Returns the trimmed text.
    public static String requireNonBlank(String input, String fieldName) throws InvalidInputException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return input.trim();
    }

    // A very simple email check: something@something.something
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.]+$");
    }
}
