package com.info2.students_management_app.repository;

import com.info2.students_management_app.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}