# Student Management System

A web-based Student Management System developed using Java Spring Boot, MySQL, HTML, and Thymeleaf.

## Project Overview

The Student Management System helps manage student information through separate login access for students and faculty.

Students can view their own details, while faculty can manage and view student records.

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- HTML
- CSS
- Thymeleaf
- Maven

## Features

### Student
- Student registration using roll number.
- Secure student login.
- View personal student details.
- Logout functionality.

### Faculty
- Secure faculty login.
- View all student details.
- Add new students.
- Update student information.
- Delete student records.
- Search students by name or roll number.
- Filter students by department.
- View total student count.

## Project Structure

```text
studentmanagement/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/studentmanagement/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   └── resources/
│   │       ├── templates/
│   │       └── application.properties
├── screenshots/
├── pom.xml
└── README.md
```



## Database

Database: MySQL

Database name: `student_db`

Tables:
- students
- users

## How to Run the Project

1. Install Java 21.
2. Install MySQL.
3. Create a database named `student_db`.
4. Configure your MySQL username and password in `application.properties`.
5. Open the project in Eclipse or another Java IDE.
6. Run `StudentmanagementApplication.java`.
7. Open your browser and visit:

   `http://localhost:8081/login`

## Security

- Spring Security authentication.
- Role-based access for students and faculty.
- BCrypt password hashing.
- Protected faculty and student pages.

## Author

Developed as a BTech academic project.

## Future Enhancements

- Student profile photo upload.
- Password reset functionality.
- Attendance management.
- Student performance reports.
- Export student details to Excel or PDF.

## Screenshots

### Login Page
![Login Page](screenshots/login.png)

### Student Registration
![Student Registration](screenshots/register.png)

### Student Dashboard
![Student Dashboard](screenshots/studentdashboard.png)

### Faculty Dashboard
![Faculty Dashboard](screenshots/facultydashboard.png/facultydashboardd.png)

### Add Student
![Add Student](screenshots/addstudent.png)