package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static final StudentService studentService =
            new StudentService(new StudentRepository());

    private static final CourseService courseService =
            new CourseService(new CourseRepository());

    private static final EnrollmentService enrollmentService =
            new EnrollmentService(
                    new EnrollmentRepository(),
                    studentService,
                    courseService
            );

    public static void main(String[] args) {

        System.out.println(AppConstants.SEPARATOR);
        System.out.println("Welcome to " + AppConstants.APP_NAME);
        System.out.println("Student & Course Management System");
        System.out.println(AppConstants.SEPARATOR);

        boolean running = true;

        while (running) {

            System.out.println("\nMAIN MENU");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");

            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {

                    case 1:
                        studentMenu();
                        break;

                    case 2:
                        courseMenu();
                        break;

                    case 3:
                        enrollmentMenu();
                        break;

                    case 0:
                        running = false;
                        System.out.println("Thank you for using LearnTrack!");
                        break;

                    default:
                        System.out.println("Invalid menu option.");
                }

            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    //// ---------------- STUDENT MENU ----------

    private static void studentMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\nSTUDENT MANAGEMENT");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("0. Back");

            int choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        String firstName = readText("First name: ");
                        String lastName = readText("Last name: ");
                        String email = readText("Email: ");
                        String batch = readText("Batch: ");

                        Student student = studentService.addStudent(
                                firstName, lastName, email, batch
                        );

                        System.out.println(
                                "Student added successfully! ID: "
                                        + student.getId()
                        );
                        break;

                    case 2:
                        ArrayList<Student> students =
                                studentService.listStudents();

                        if (students.isEmpty()) {
                            System.out.println("No students found.");
                        } else {
                            for (Student s : students) {
                                System.out.println(s);
                            }
                        }
                        break;

                    case 3:
                        int studentId = readInt("Enter student ID: ");

                        System.out.println(
                                studentService.findStudentById(studentId)
                        );
                        break;

                    case 4:
                        int updateId = readInt("Enter student ID: ");

                        String newFirstName =
                                readText("New first name: ");

                        String newLastName =
                                readText("New last name: ");

                        String newEmail =
                                readText("New email: ");

                        String newBatch =
                                readText("New batch: ");

                        studentService.updateStudent(
                                updateId,
                                newFirstName,
                                newLastName,
                                newEmail,
                                newBatch
                        );

                        System.out.println("Student updated successfully.");
                        break;

                    case 5:
                        int deactivateId =
                                readInt("Enter student ID: ");

                        studentService.removeStudent(deactivateId);

                        System.out.println("Student deactivated.");
                        break;

                    case 0:
                        back = true;
                        break;

                    default:
                        System.out.println("Invalid menu option.");
                }

            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // -------------- COURSE MENU -------------

    private static void courseMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\nCOURSE MANAGEMENT");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course by ID");
            System.out.println("4. Activate Course");
            System.out.println("5. Deactivate Course");
            System.out.println("0. Back");

            int choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        String name = readText("Course name: ");
                        String description =
                                readText("Course description: ");

                        int duration =
                                readInt("Duration in weeks: ");

                        Course course = courseService.addCourse(
                                name, description, duration
                        );

                        System.out.println(
                                "Course added successfully! ID: "
                                        + course.getId()
                        );
                        break;

                    case 2:
                        ArrayList<Course> courses =
                                courseService.listCourses();

                        if (courses.isEmpty()) {
                            System.out.println("No courses found.");
                        } else {
                            for (Course c : courses) {
                                System.out.println(c);
                            }
                        }
                        break;

                    case 3:
                        int courseId = readInt("Enter course ID: ");

                        System.out.println(
                                courseService.findCourseById(courseId)
                        );
                        break;

                    case 4:
                        int activateId =
                                readInt("Enter course ID: ");

                        courseService.activateCourse(activateId);

                        System.out.println("Course activated.");
                        break;

                    case 5:
                        int deactivateId =
                                readInt("Enter course ID: ");

                        courseService.deactivateCourse(deactivateId);

                        System.out.println("Course deactivated.");
                        break;

                    case 0:
                        back = true;
                        break;

                    default:
                        System.out.println("Invalid menu option.");
                }

            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ENROLLMENT MENU

    private static void enrollmentMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\nENROLLMENT MANAGEMENT");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View Student Enrollments");
            System.out.println("3. View All Enrollments");
            System.out.println("4. Mark Enrollment Completed");
            System.out.println("5. Cancel Enrollment");
            System.out.println("0. Back");

            int choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        int studentId =
                                readInt("Enter student ID: ");

                        int courseId =
                                readInt("Enter course ID: ");

                        Enrollment enrollment =
                                enrollmentService.enrollStudent(
                                        studentId, courseId
                                );

                        System.out.println(
                                "Enrollment successful! Enrollment ID: "
                                        + enrollment.getId()
                        );
                        break;

                    case 2:
                        int searchId =
                                readInt("Enter student ID: ");

                        ArrayList<Enrollment> studentEnrollments =
                                enrollmentService.getStudentEnrollments(
                                        searchId
                                );

                        if (studentEnrollments.isEmpty()) {
                            System.out.println(
                                    "No enrollments found for this student."
                            );
                        } else {
                            for (Enrollment e : studentEnrollments) {
                                System.out.println(e);
                            }
                        }
                        break;

                    case 3:
                        ArrayList<Enrollment> allEnrollments =
                                enrollmentService.listEnrollments();

                        if (allEnrollments.isEmpty()) {
                            System.out.println("No enrollments found.");
                        } else {
                            for (Enrollment e : allEnrollments) {
                                System.out.println(e);
                            }
                        }
                        break;

                    case 4:
                        int completeId =
                                readInt("Enter enrollment ID: ");

                        enrollmentService.updateEnrollmentStatus(
                                completeId,
                                EnrollmentStatus.COMPLETED
                        );

                        System.out.println(
                                "Enrollment marked as completed."
                        );
                        break;

                    case 5:
                        int cancelId =
                                readInt("Enter enrollment ID: ");

                        enrollmentService.updateEnrollmentStatus(
                                cancelId,
                                EnrollmentStatus.CANCELLED
                        );

                        System.out.println("Enrollment cancelled.");
                        break;

                    case 0:
                        back = true;
                        break;

                    default:
                        System.out.println("Invalid menu option.");
                }

            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // INPUT HELPERS

    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter a valid whole number."
                );
            }
        }
    }

    private static String readText(String message) {

        System.out.print(message);
        return scanner.nextLine();
    }
}
