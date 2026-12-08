package com.hcl.basicMockito.repository;

import com.hcl.basicMockito.entity.Student;

import java.util.Optional;

public interface studentRepository {
    Student save(Student student);
    Optional<Student>existsByEmail(String email);
    boolean deleteById(Long id);
}
