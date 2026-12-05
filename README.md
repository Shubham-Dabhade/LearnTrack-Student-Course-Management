
# LearnTrack - Student & Course Management System

## Project Description

LearnTrack is a console-based Student and Course Management System
developed using Core Java.

The application allows administrators to manage students, courses,
and enrollments using a menu-driven interface.

All application data is stored in memory using ArrayList.

## Features

### Student Management
- Add new students
- View all students
- Search students by ID
- Update student details
- Deactivate students

### Course Management
- Add new courses
- View all courses
- Search courses by ID
- Activate and deactivate courses

### Enrollment Management
- Enroll students into courses
- View student enrollments
- View all enrollments
- Mark enrollments as completed or cancelled

## Technologies Used

- Java
- Object-Oriented Programming
- ArrayList
- Exception Handling
- Java Enums
- IntelliJ IDEA

## Project Structure

- entity: Application entities
- repository: In-memory data storage
- service: Business logic
- ui: Console user interface
- exception: Custom exceptions
- util: Utility classes
- enums: Application states
- constants: Application constants

## Class Diagram

```mermaid
classDiagram
    Person <|-- Student

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName()
    }

    class Student {
        -String batch
        -boolean active
        +getDisplayName()
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
    }

    Student "1" --> "*" Enrollment
    Course "1" --> "*" Enrollment

    StudentService --> StudentRepository
    CourseService --> CourseRepository
    EnrollmentService --> EnrollmentRepository
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
```

## How to Run

1. Install JDK 17 or newer.
2. Clone the repository.
3. Open the project in IntelliJ IDEA.
4. Locate Main.java in the ui package.
5. Run the Main class.

## Data Storage

The application uses ArrayList for in-memory storage.
Data is reset whenever the application is restarted.

## Author

Shubham Dabhade
