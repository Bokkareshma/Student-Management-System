package com.example.studentmanagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentmanagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // Search students by name
    List<Student> findByNameContainingIgnoreCase(String name);

    // Search students by roll number
    List<Student> findByRollNoContainingIgnoreCase(String rollNo);

    // Search using name or roll number
    List<Student> findByNameContainingIgnoreCaseOrRollNoContainingIgnoreCase(
            String name, String rollNo);

    // Find one student using exact roll number
    Optional<Student> findByRollNo(String rollNo);

    // Count students by department
    long countByDepartmentIgnoreCase(String department);

    // Display students by department
    List<Student> findByDepartmentIgnoreCase(String department);
}