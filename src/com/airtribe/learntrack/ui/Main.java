package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.TrainerService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Console UI. Its only jobs are: show menus, read input, call services, print results.
 * No business rules here — those live in the service classes.
 */
public class Main {

    // static: one shared Scanner and one set of services for the whole app.
    // main() is static, so the fields it uses must be static too.
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final TrainerService trainerService = new TrainerService();
    // Same student/course services are passed in, so enrollments see the same data.
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   LearnTrack - Student & Course Manager");
        System.out.println("=========================================");
        loadSampleData();

        try {
            runMainMenu();
        } catch (NoSuchElementException e) {
            // Happens if the input stream closes (e.g. Ctrl+D / Ctrl+Z). Exit cleanly, no stack trace.
            System.out.println("\nInput closed. Exiting LearnTrack.");
        }
    }

    // ===================== Main menu =====================

    private static void runMainMenu() {
        int choice;
        // do-while: the menu must be shown at least once, so check the condition at the END.
        do {
            System.out.println("\n----------- MAIN MENU -----------");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. View All People (Students + Trainers)");
            System.out.println("0. Exit");
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> runStudentMenu();
                case 2 -> runCourseMenu();
                case 3 -> runEnrollmentMenu();
                case 4 -> showAllPeople();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Option " + choice + " not found. Please try again.");
            }
        } while (choice != 0);
    }

    // ===================== Student menu =====================

    private static void runStudentMenu() {
        boolean back = false;
        // while loop: keep showing the sub-menu until the user chooses "Back".
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Search students by name");
            System.out.println("5. Update student email/batch");
            System.out.println("6. Deactivate a student");
            System.out.println("0. Back");
            int choice = readInt("Choose an option: ");

            // Each service call may throw; one try-catch handles all of them with a clean message.
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> printList(studentService.listStudents(), "No students added yet.");
                    case 3 -> System.out.println(studentService.findStudentById(readInt("Enter student ID: ")));
                    case 4 -> printList(studentService.searchStudentsByName(readLine("Enter name to search: ")),
                            "No students match that name.");
                    case 5 -> updateStudent();
                    case 6 -> deactivateStudent();
                    case 0 -> back = true;
                    default -> System.out.println("Option " + choice + " not found.");
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addStudent() throws InvalidInputException {
        String first = readLine("First name: ");
        String last = readLine("Last name: ");
        String email = readLine("Email (press Enter to skip): ");
        String batch = readLine("Batch (e.g. Nov-2026): ");

        // Pick the overloaded service method based on whether an email was given.
        Student student = email.isBlank()
                ? studentService.addStudent(first, last, batch)
                : studentService.addStudent(first, last, email, batch);
        System.out.println("Student added -> " + student);
    }

    private static void updateStudent() throws EntityNotFoundException, InvalidInputException {
        int id = readInt("Enter student ID: ");
        String email = readLine("New email (Enter to keep current): ");
        String batch = readLine("New batch (Enter to keep current): ");
        System.out.println("Updated -> " + studentService.updateStudent(id, email, batch));
    }

    private static void deactivateStudent() throws EntityNotFoundException {
        int id = readInt("Enter student ID to deactivate: ");
        studentService.deactivateStudent(id);
        System.out.println("Student " + id + " is now inactive.");
    }

    // ===================== Course menu =====================

    private static void runCourseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add new course");
            System.out.println("2. View all courses");
            System.out.println("3. Activate a course");
            System.out.println("4. Deactivate a course");
            System.out.println("0. Back");
            int choice = readInt("Choose an option: ");

            try {
                switch (choice) {
                    case 1 -> addCourse();
                    case 2 -> printList(courseService.listCourses(), "No courses added yet.");
                    case 3 -> changeCourseStatus(true);
                    case 4 -> changeCourseStatus(false);
                    case 0 -> back = true;
                    default -> System.out.println("Option " + choice + " not found.");
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addCourse() throws InvalidInputException {
        String name = readLine("Course name: ");
        String description = readLine("Description (press Enter to skip): ");
        int weeks = readInt("Duration in weeks: ");

        Course course = description.isBlank()
                ? courseService.addCourse(name, weeks)
                : courseService.addCourse(name, description, weeks);
        System.out.println("Course added -> " + course);
    }

    private static void changeCourseStatus(boolean active) throws EntityNotFoundException {
        int id = readInt("Enter course ID: ");
        courseService.setCourseActive(id, active);
        System.out.println("Course " + id + " is now " + (active ? "ACTIVE." : "INACTIVE."));
    }

    // ===================== Enrollment menu =====================

    private static void runEnrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll a student in a course");
            System.out.println("2. View enrollments for a student");
            System.out.println("3. Mark enrollment as COMPLETED");
            System.out.println("4. Mark enrollment as CANCELLED");
            System.out.println("5. View all enrollments + completion rate");
            System.out.println("0. Back");
            int choice = readInt("Choose an option: ");

            try {
                switch (choice) {
                    case 1 -> enrollStudent();
                    case 2 -> viewEnrollmentsForStudent();
                    case 3 -> changeEnrollmentStatus(EnrollmentStatus.COMPLETED);
                    case 4 -> changeEnrollmentStatus(EnrollmentStatus.CANCELLED);
                    case 5 -> viewAllEnrollments();
                    case 0 -> back = true;
                    default -> System.out.println("Option " + choice + " not found.");
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void enrollStudent() throws EntityNotFoundException, InvalidInputException {
        int studentId = readInt("Student ID: ");
        int courseId = readInt("Course ID: ");
        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Enrolled -> " + enrollment);
    }

    private static void viewEnrollmentsForStudent() throws EntityNotFoundException {
        int studentId = readInt("Student ID: ");
        List<Enrollment> list = enrollmentService.getEnrollmentsForStudent(studentId);
        if (list.isEmpty()) {
            System.out.println("This student has no enrollments.");
            return;
        }
        for (Enrollment e : list) {
            // Show the course name too, so the output is easier to read than just an ID.
            String courseName = courseService.findCourseById(e.getCourseId()).getCourseName();
            System.out.println(e + " | " + courseName);
        }
    }

    private static void changeEnrollmentStatus(EnrollmentStatus status)
            throws EntityNotFoundException, InvalidInputException {
        int id = readInt("Enrollment ID: ");
        System.out.println("Updated -> " + enrollmentService.updateStatus(id, status));
    }

    private static void viewAllEnrollments() {
        printList(enrollmentService.listEnrollments(), "No enrollments yet.");
        System.out.printf("Completion rate: %.1f%%%n", enrollmentService.getCompletionRate());
    }

    // ===================== Polymorphism demo =====================

    /**
     * Students and Trainers go into ONE List<Person>.
     * Calling getDisplayName() on each runs the overridden version of the real object:
     * Students show their batch, Trainers show their expertise. Same call, different behaviour.
     */
    private static void showAllPeople() {
        List<Person> people = new ArrayList<>();
        people.addAll(studentService.listStudents());   // Student IS-A Person, so this is allowed
        people.addAll(trainerService.listTrainers());   // Trainer IS-A Person too

        if (people.isEmpty()) {
            System.out.println("No people in the system yet.");
            return;
        }
        for (Person p : people) {
            System.out.println("- " + p.getDisplayName());
        }
    }

    // ===================== Input helpers =====================

    // Keeps asking until the user types a valid whole number.
    private static int readInt(String prompt) {
        while (true) {
            try {
                return InputValidator.parseInt(readLine(prompt));
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // Generic helper: prints any list, or a message if it's empty. <T> works for Student, Course, Enrollment...
    private static <T> void printList(List<T> items, String emptyMessage) {
        if (items.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (T item : items) {
            System.out.println(item);
        }
    }

    // A little starter data so the app can be tried right away.
    private static void loadSampleData() {
        try {
            studentService.addStudent("Aarav", "Sharma", "aarav@example.com", "Nov-2026");
            studentService.addStudent("Diya", "Patel", "Nov-2026");   // overload without email
            courseService.addCourse("Core Java", "OOP, collections and exceptions", 6);
            courseService.addCourse("DSA Fundamentals", 10);         // overload without description
            trainerService.addTrainer("Neha", "Verma", "neha@example.com", "Java");
            System.out.println("(Sample data loaded: 2 students, 2 courses, 1 trainer)");
        } catch (InvalidInputException e) {
            System.out.println("Could not load sample data: " + e.getMessage());
        }
    }
}
