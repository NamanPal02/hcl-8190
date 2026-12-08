package com.hcl.basicMockito.service;

import com.hcl.basicMockito.entity.Student;
import com.hcl.basicMockito.repository.studentRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Service layer encapsulating business logic for {@link Student} operations.
 */
@Service
public class studentService {

    private final studentRepository studentRepository;

    public studentService(studentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Registers and persists a new student after verifying the email is valid and unused.
     */
    public Student createStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student must not be null");
        }
        validateEmail(student.getEmail());

        if (studentRepository.existsByEmail(student.getEmail()).isPresent()) {
            throw new IllegalStateException("Student already exists with email: " + student.getEmail());
        }

        return studentRepository.save(student);
    }

    /**
     * Finds a student by email address.
     */
    public Optional<Student> findStudentByEmail(String email) {
        validateEmail(email);
        return studentRepository.existsByEmail(email);
    }

    /**
     * Retrieves a student by email address, throwing if no match exists.
     */
    public Student getStudentByEmail(String email) {
        return findStudentByEmail(email)
                .orElseThrow(() -> new NoSuchElementException("Student not found with email: " + email));
    }

    /**
     * Deletes a student by ID and returns whether a record was removed.
     */
    public boolean deleteStudentById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Student ID must be a positive number");
        }
        return studentRepository.deleteById(id);
    }

    private void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Student email must not be null or blank");
        }
    }
}
