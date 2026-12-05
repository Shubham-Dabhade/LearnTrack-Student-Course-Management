package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class CourseService {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public Course addCourse(String name, String description,
                            int duration) {

        name = InputValidator.validateText(name, "Course name");
        description = InputValidator.validateText(
                description, "Description"
        );

        InputValidator.validatePositiveNumber(
                duration, "Duration"
        );

        Course course = new Course(
                IdGenerator.getNextCourseId(),
                name,
                description,
                duration
        );

        repository.addCourse(course);

        return course;
    }

    public ArrayList<Course> listCourses() {
        return repository.getAllCourses();
    }

    public Course findCourseById(int id) {

        Course course = repository.findById(id);

        if (course == null) {
            throw new EntityNotFoundException(
                    "Course with ID " + id + " not found."
            );
        }

        return course;
    }

    public void deactivateCourse(int id) {

        Course course = findCourseById(id);
        course.setActive(false);
    }

    public void activateCourse(int id) {

        Course course = findCourseById(id);
        course.setActive(true);
    }
}
