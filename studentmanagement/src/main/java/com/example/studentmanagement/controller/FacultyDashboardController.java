package com.example.studentmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.studentmanagement.repository.StudentRepository;

@Controller
public class FacultyDashboardController {

    private final StudentRepository studentRepository;

    public FacultyDashboardController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Display all students
    @GetMapping("/faculty/dashboard")
    public String facultyDashboard(Model model) {

        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("totalStudents", studentRepository.count());

        return "faculty-dashboard";
    }

    // Search by name or roll number
    @GetMapping("/faculty/search")
    public String searchStudents(
            @RequestParam(required = false, defaultValue = "") String keyword,
            Model model) {

        keyword = keyword.trim();

        if (keyword.isEmpty()) {
            model.addAttribute("students", studentRepository.findAll());
        } else {
            model.addAttribute("students",
                    studentRepository
                    .findByNameContainingIgnoreCaseOrRollNoContainingIgnoreCase(
                            keyword, keyword));
        }

        model.addAttribute("totalStudents", studentRepository.count());
        model.addAttribute("keyword", keyword);

        return "faculty-dashboard";
    }

    // Filter by department
    @GetMapping("/faculty/filter")
    public String filterStudents(
            @RequestParam(required = false, defaultValue = "") String department,
            Model model) {

        department = department.trim();

        if (department.isEmpty()) {
            model.addAttribute("students", studentRepository.findAll());
        } else {
            model.addAttribute("students",
                    studentRepository.findByDepartmentIgnoreCase(department));
        }

        model.addAttribute("totalStudents", studentRepository.count());
        model.addAttribute("selectedDepartment", department);

        return "faculty-dashboard";
    }
}