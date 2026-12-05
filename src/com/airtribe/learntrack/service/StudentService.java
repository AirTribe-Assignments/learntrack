package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * All the rules for managing students live here, NOT in Main.
 * Main only asks for input and calls these methods (separation of concerns).
 */
public class StudentService {

    // ArrayList grows by itself as we add students — an array would need a fixed size up front.
    private final List<Student> students = new ArrayList<>();

    // ---------- Create ----------

    // Overload 1: student without email.
    public Student addStudent(String firstName, String lastName, String batch) throws InvalidInputException {
        return addStudent(firstName, lastName, null, batch);
    }

    // Overload 2: student with email. Both overloads end up here, so validation is written once.
    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        String first = InputValidator.requireNonBlank(firstName, "First name");
        String last = InputValidator.requireNonBlank(lastName, "Last name");
        String cleanBatch = InputValidator.requireNonBlank(batch, "Batch");

        if (email != null) {
            if (!InputValidator.isValidEmail(email)) {
                throw new InvalidInputException("'" + email + "' is not a valid email address.");
            }
            if (isEmailTaken(email)) {
                throw new InvalidInputException("A student with email " + email + " already exists.");
            }
        }

        int id = IdGenerator.getNextStudentId();   // static method call — no object needed
        Student student = (email == null)
                ? new Student(id, first, last, cleanBatch)          // constructor without email
                : new Student(id, first, last, email, cleanBatch);  // constructor with email
        students.add(student);
        return student;
    }

    // ---------- Read ----------

    /**
     * Returns a COPY of the list so outside code can't add/remove students directly
     * and skip our validation. This keeps the list encapsulated.
     */
    public List<Student> listStudents() {
        return new ArrayList<>(students);
    }

    // Overload: list only active (or only inactive) students.
    public List<Student> listStudents(boolean activeOnly) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (!activeOnly || s.isActive()) {
                result.add(s);
            }
        }
        return result;
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        // Loop finished without returning -> no such student.
        throw new EntityNotFoundException("Student", id);
    }

    // Case-insensitive search on first or last name.
    public List<Student> searchStudentsByName(String keyword) {
        List<Student> matches = new ArrayList<>();
        String lower = keyword.trim().toLowerCase();
        for (Student s : students) {
            if (s.getFirstName().toLowerCase().contains(lower)
                    || s.getLastName().toLowerCase().contains(lower)) {
                matches.add(s);
            }
        }
        return matches;
    }

    // ---------- Update ----------

    // Pass null (or blank) for any field you don't want to change.
    public Student updateStudent(int id, String newEmail, String newBatch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);

        if (newEmail != null && !newEmail.isBlank()) {
            if (!InputValidator.isValidEmail(newEmail)) {
                throw new InvalidInputException("'" + newEmail + "' is not a valid email address.");
            }
            student.setEmail(newEmail.trim());
        }
        if (newBatch != null && !newBatch.isBlank()) {
            student.setBatch(newBatch.trim());
        }
        return student;
    }

    /**
     * Soft delete: we keep the record but mark it inactive.
     * Old enrollments still point to this student ID, so deleting it would leave them orphaned.
     */
    public void deactivateStudent(int id) throws EntityNotFoundException {
        findStudentById(id).setActive(false);
    }

    // ---------- Delete ----------

    // Hard delete, kept for completeness. The menu uses deactivateStudent instead.
    public void removeStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        students.remove(student);
    }

    // ---------- Helpers ----------

    /**
     * No access modifier = "default" (package-private) access.
     * Only classes in the same package (service) can call this; Main in the ui package cannot.
     * It's an internal helper, so there's no reason to make it public.
     */
    boolean isEmailTaken(String email) {
        for (Student s : students) {
            if (email.equalsIgnoreCase(s.getEmail())) {
                return true;
            }
        }
        return false;
    }
}
