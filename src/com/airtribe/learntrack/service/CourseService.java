package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Business logic for courses.
 */
public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    // Overload 1: course without a description.
    public Course addCourse(String courseName, int durationInWeeks) throws InvalidInputException {
        return addCourse(courseName, "", durationInWeeks);
    }

    // Overload 2: full details.
    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        String name = InputValidator.requireNonBlank(courseName, "Course name");
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration must be at least 1 week.");
        }
        String desc = (description == null) ? "" : description.trim();

        Course course = new Course(IdGenerator.getNextCourseId(), name, desc, durationInWeeks);
        courses.add(course);
        return course;
    }

    public List<Course> listCourses() {
        return new ArrayList<>(courses);   // copy, so callers can't modify our list directly
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        for (Course c : courses) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course", id);
    }

    // One method handles both activate (true) and deactivate (false).
    public void setCourseActive(int id, boolean active) throws EntityNotFoundException {
        findCourseById(id).setActive(active);
    }
}
