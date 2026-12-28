package com.example.studentmanagement.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.studentmanagement.entity.User;
import com.example.studentmanagement.repository.UserRepository;

@Component
public class FacultyAccountSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public FacultyAccountSeeder(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (!userRepository.existsByLoginId("FAC001")) {

            User faculty = new User();

            faculty.setName("Faculty");
            faculty.setLoginId("FAC001");
            faculty.setPassword(
                    passwordEncoder.encode("Faculty@123")
            );
            faculty.setRole("FACULTY");

            userRepository.save(faculty);

            System.out.println("Faculty account created successfully!");
        }
    }
}