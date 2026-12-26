package com.training.student.service;

import java.util.List;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void registerStudent(Student student) {
        validate(student);
        if (repository.findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException("ID already exists: " + student.getId());
        }
        repository.save(student);
    }

    public List<Student> listStudents() {
        return repository.findAll();
    }

    public Student findStudent(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }

    public void updateStudent(Student student) {
        validate(student);
        if (!repository.update(student)) {
            throw new IllegalArgumentException("Student not found: " + student.getId());
        }
    }

    public void deleteStudent(int id) {
        if (!repository.deleteById(id)) {
            throw new IllegalArgumentException("Student not found: " + id);
        }
    }

    private void validate(Student s) {
        if (s.getFullName() == null || s.getFullName().trim().length() < 2) {
            throw new IllegalArgumentException("Name needs at least 2 characters");
        }
        if (s.getEmail() == null || !s.getEmail().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (s.getCourse() == null || s.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Course is required");
        }
        if (s.getAge() < 16 || s.getAge() > 100) {
            throw new IllegalArgumentException("Age must be 16 to 100");
        }
    }
}
