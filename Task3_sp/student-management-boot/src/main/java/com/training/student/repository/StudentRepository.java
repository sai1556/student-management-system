package com.training.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.training.student.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}