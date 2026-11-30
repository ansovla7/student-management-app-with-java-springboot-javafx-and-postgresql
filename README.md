**Student & Course Management — Java OOP Practice**

*A full-stack Java application to manage students, courses and enrollments, built as a practice project for the POO Java 2 course (EPO / IGIT — Génie Informatique 2, Dr Mamadou DIARRA*

1. Backend: Java + Spring Boot REST API (Spring Data JPA)
2. Frontend: JavaFX desktop app (MVC + FXML)
3. Database: PostgreSQL

Objectives
1. Register students and manage their personal information
2. Manage the courses on offer (title, description, teacher, credits)
3. Enroll students in courses
4. Provide a simple user interface to view and manipulate the data

Architecture -- Request flow

1. The client (JavaFX app or Postman) sends an HTTP request.
2. The Controller receives it and calls the Service.
3. The Service uses the Repository to talk to PostgreSQL.
4. Data is returned to the client as JSON.

Progress
1. PostgreSQL database and tables
2. Entities Student, Course, Enrollment
3. Repositories (Spring Data JPA)
4. Service layer
5. REST controllers (full CRUD)
6. API tested with Postman
7. JavaFX screen: add a student
8. JavaFX screen: create a course
9. JavaFX screen: enroll a student
10. JavaFX screen: students and their courses
11. Frontend form validation
