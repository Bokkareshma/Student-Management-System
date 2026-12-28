
package com.example.studentmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Add student
    public Student addStudent(Student student) {
        return repository.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Student not found"));
    }

    // Update student
    public Student updateStudent(Long id, Student student) {

        Student existing = getStudentById(id);

        existing.setRollNo(student.getRollNo());
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setDepartment(student.getDepartment());
        existing.setAge(student.getAge());

        return repository.save(existing);
    }

    // Delete student
    public void deleteStudent(Long id) {
        repository.delete(getStudentById(id));
    }

    // Search students by name
    public List<Student> searchStudents(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    // Total student count
    public long getTotalStudents() {
        return repository.count();
    }

    // Count students by department
    public long getStudentsByDepartment(String department) {
        return repository.countByDepartmentIgnoreCase(department);
    }

    // Filter students by department
    public List<Student> filterByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }
}
