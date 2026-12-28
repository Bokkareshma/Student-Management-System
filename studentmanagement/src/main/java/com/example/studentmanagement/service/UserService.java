package com.example.studentmanagement.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.entity.User;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       StudentRepository studentRepository,
                       PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerStudent(String loginId, String password) {

        // Check whether login ID already exists
        if (userRepository.existsByLoginId(loginId)) {
            throw new RuntimeException("Login ID already registered!");
        }

        // Check whether student roll number exists
        Student student = studentRepository.findByRollNo(loginId)
                .orElseThrow(() ->
                    new RuntimeException("Invalid student roll number!"));

        // Create new user
        User user = new User();

        user.setName(student.getName());
        user.setLoginId(loginId);
        user.setPassword(passwordEncoder.encode(password));

        // Students cannot register as faculty
        user.setRole("STUDENT");

        userRepository.save(user);
    }
}