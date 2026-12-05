package com.airtribe.learntrack.util;

/**
 * Hands out unique IDs for every entity type.
 *
 * Why static?
 *  - The counters must be SHARED by the whole program. If they were instance fields,
 *    every new IdGenerator object would start again from 1 and we'd get duplicate IDs.
 *  - Static methods can be called without creating an object: IdGenerator.getNextStudentId().
 */
public final class IdGenerator {   // final = nobody can extend this utility class

    // private static: one copy for the whole program, hidden from other classes.
    private static int studentIdCounter = 0;
    private static int courseIdCounter = 0;
    private static int enrollmentIdCounter = 0;
    private static int trainerIdCounter = 0;

    // Private constructor stops anyone from writing "new IdGenerator()".
    private IdGenerator() {
    }

    public static int getNextStudentId() {
        return ++studentIdCounter;   // pre-increment: add 1 first, then return -> first ID is 1
    }

    public static int getNextCourseId() {
        return ++courseIdCounter;
    }

    public static int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }

    public static int getNextTrainerId() {
        return ++trainerIdCounter;
    }
}
