package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            StudentService studentService,
            CourseService courseService) {

        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {

        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);

        if (!student.isActive()) {
            throw new InvalidInputException(
                    "Cannot enroll an inactive student."
            );
        }

        if (!course.isActive()) {
            throw new InvalidInputException(
                    "Cannot enroll in an inactive course."
            );
        }

        for (Enrollment enrollment :
                enrollmentRepository.getAllEnrollments()) {

            if (enrollment.getStudentId() == studentId
                    && enrollment.getCourseId() == courseId
                    && enrollment.getStatus() == EnrollmentStatus.ACTIVE) {

                throw new InvalidInputException(
                        "Student is already enrolled in this course."
                );
            }
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId
        );

        enrollmentRepository.addEnrollment(enrollment);

        return enrollment;
    }

    public ArrayList<Enrollment> getStudentEnrollments(int studentId) {

        studentService.findStudentById(studentId);

        return enrollmentRepository.findByStudentId(studentId);
    }

    public ArrayList<Enrollment> listEnrollments() {
        return enrollmentRepository.getAllEnrollments();
    }

    public void updateEnrollmentStatus(
            int enrollmentId, EnrollmentStatus status) {

        Enrollment enrollment =
                enrollmentRepository.findById(enrollmentId);

        if (enrollment == null) {
            throw new EntityNotFoundException(
                    "Enrollment with ID " + enrollmentId + " not found."
            );
        }

        if (status == null) {
            throw new InvalidInputException("Invalid enrollment status.");
        }

        enrollment.setStatus(status);
    }
}
