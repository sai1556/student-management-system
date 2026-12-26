package com.training.student.repository;

import java.util.List;
import java.util.Optional;

import com.training.student.model.Student;

public interface StudentRepository {
    void save(Student student);
    List<Student> findAll();
    Optional<Student> findById(int id);   // empty if not found
    boolean update(Student student);      // false if not found
    boolean deleteById(int id);           // false if not found
}