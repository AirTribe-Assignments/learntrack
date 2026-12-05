package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

/**
 * Business logic for enrollments.
 * Needs the student and course services to check that the IDs really exist.
 */
public class EnrollmentService {

    private final List<Enrollment> enrollments = new ArrayList<>();
    private final StudentService studentService;
    private final CourseService courseService;

    // The services are passed in from outside (Main), so all three share the SAME data.
    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * Enrolls a student in a course after checking every rule:
     *  - both IDs exist          (else EntityNotFoundException)
     *  - both are active         (else InvalidInputException)
     *  - not already enrolled    (else InvalidInputException)
     */
    public Enrollment enrollStudent(int studentId, int courseId)
            throws EntityNotFoundException, InvalidInputException {
        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);

        if (!student.isActive()) {
            throw new InvalidInputException("Student " + studentId + " is inactive and cannot be enrolled.");
        }
        if (!course.isActive()) {
            throw new InvalidInputException("Course " + courseId + " is inactive and not open for enrollment.");
        }
        if (hasActiveEnrollment(studentId, courseId)) {
            throw new InvalidInputException(student.getDisplayName()
                    + " is already actively enrolled in " + course.getCourseName() + ".");
        }

        Enrollment enrollment = new Enrollment(IdGenerator.getNextEnrollmentId(), studentId, courseId);
        enrollments.add(enrollment);
        return enrollment;
    }

    public List<Enrollment> listEnrollments() {
        return new ArrayList<>(enrollments);
    }

    public List<Enrollment> getEnrollmentsForStudent(int studentId) throws EntityNotFoundException {
        studentService.findStudentById(studentId);   // throws if the student doesn't exist
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) {
                result.add(e);
            }
        }
        return result;
    }

    public Enrollment findEnrollmentById(int id) throws EntityNotFoundException {
        for (Enrollment e : enrollments) {
            if (e.getId() == id) {
                return e;
            }
        }
        throw new EntityNotFoundException("Enrollment", id);
    }

    /**
     * Changes status to COMPLETED or CANCELLED.
     * Only ACTIVE enrollments can change — a finished or cancelled one is closed.
     */
    public Enrollment updateStatus(int enrollmentId, EnrollmentStatus newStatus)
            throws EntityNotFoundException, InvalidInputException {
        Enrollment enrollment = findEnrollmentById(enrollmentId);

        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException("Enrollment " + enrollmentId + " is already "
                    + enrollment.getStatus() + " and can't be changed.");
        }
        if (newStatus == EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException("Enrollment is already ACTIVE.");
        }
        enrollment.setStatus(newStatus);
        return enrollment;
    }

    /**
     * Percentage of enrollments that are COMPLETED.
     * Typecasting: completed and total are ints. Casting to double before dividing
     * avoids integer division (e.g. 1 / 3 would give 0 instead of 0.333...).
     */
    public double getCompletionRate() {
        if (enrollments.isEmpty()) {
            return 0.0;   // avoid dividing by zero
        }
        int completed = 0;
        for (Enrollment e : enrollments) {
            if (e.getStatus() == EnrollmentStatus.COMPLETED) {
                completed++;
            }
        }
        return (double) completed / enrollments.size() * 100;
    }

    // private: only this class needs it.
    private boolean hasActiveEnrollment(int studentId, int courseId) {
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId && e.getCourseId() == courseId
                    && e.getStatus() == EnrollmentStatus.ACTIVE) {
                return true;
            }
        }
        return false;
    }
}
