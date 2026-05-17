package com.testapi.testapi.service;

import com.testapi.testapi.model.Student;
import com.testapi.testapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
    }

    @Transactional
    public Student createStudent(Student student) {
        // simple uniqueness check
        repository.findByEmail(student.getEmail()).ifPresent(s -> {
            throw new IllegalArgumentException("Email already in use: " + student.getEmail());
        });
        return repository.save(student);
    }

    @Transactional
    public Student updateStudent(Long id, Student updated) {
        Student existing = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setDateOfBirth(updated.getDateOfBirth());
        return repository.save(existing);
    }

    @Transactional
    public void deleteStudent(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Student not found with id: " + id);
        }
        repository.deleteById(id);
    }
}

