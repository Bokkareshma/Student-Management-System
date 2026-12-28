
package com.example.studentmanagement.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;

@Controller
public class StudentDashboardController {

    private final StudentRepository studentRepository;

    public StudentDashboardController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/student/dashboard")
    public String studentDashboard(
            Authentication authentication, Model model) {

        // Get logged-in student's roll number
        String rollNo = authentication.getName();

        // Find only that student's record
        Student student = studentRepository.findByRollNo(rollNo)
                .orElseThrow(() ->
                    new RuntimeException("Student details not found"));

        model.addAttribute("student", student);

        return "student-dashboard";
    }
}
