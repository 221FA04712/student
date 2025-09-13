package com.example.student.service;

import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo) { this.repo = repo; }
    public List<Student> getAllStudents() { return repo.findAll(); }
    public void saveStudent(Student student) { repo.save(student); }
    public Student getStudentById(Long id) { return repo.findById(id).orElse(null); }
    public void deleteStudent(Long id) { repo.deleteById(id); }
}