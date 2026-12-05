package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student addStudent(String firstName, String lastName,
                              String email, String batch) {

        firstName = InputValidator.validateText(firstName, "First name");
        lastName = InputValidator.validateText(lastName, "Last name");
        email = InputValidator.validateText(email, "Email");
        batch = InputValidator.validateText(batch, "Batch");

        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName,
                lastName,
                email,
                batch
        );

        repository.addStudent(student);

        return student;
    }

    public Student addStudent(String firstName, String lastName,
                              String batch) {

        return addStudent(firstName, lastName,
                "Not provided", batch);
    }

    public ArrayList<Student> listStudents() {
        return repository.getAllStudents();
    }

    public Student findStudentById(int id) {

        Student student = repository.findById(id);

        if (student == null) {
            throw new EntityNotFoundException(
                    "Student with ID " + id + " not found."
            );
        }

        return student;
    }

    public void removeStudent(int id) {

        Student student = findStudentById(id);
        student.setActive(false);
    }

    public void updateStudent(int id, String firstName,
                              String lastName, String email,
                              String batch) {

        Student student = findStudentById(id);

        student.setFirstName(
                InputValidator.validateText(firstName, "First name")
        );

        student.setLastName(
                InputValidator.validateText(lastName, "Last name")
        );

        student.setEmail(
                InputValidator.validateText(email, "Email")
        );

        student.setBatch(
                InputValidator.validateText(batch, "Batch")
        );
    }
}
