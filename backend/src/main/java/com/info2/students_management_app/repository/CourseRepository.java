package com.info2.students_management_app.repository;

import com.info2.students_management_app.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}