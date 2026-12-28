
package com.example.studentmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;

@Controller
@RequestMapping("/faculty")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Display add student form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    // Save student
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student) {
        service.addStudent(student);
        return "redirect:/faculty/dashboard";
    }

    // Display edit student form
    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Long id, Model model) {

        model.addAttribute(
                "student",
                service.getStudentById(id)
        );

        return "edit-student";
    }

    // Update student
    @PostMapping("/update/{id}")
    public String updateStudent(
            @PathVariable Long id,
            @ModelAttribute Student student) {

        service.updateStudent(id, student);

        return "redirect:/faculty/dashboard";
    }

    // Delete student
    @PostMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        service.deleteStudent(id);

        return "redirect:/faculty/dashboard";
    }
}
