package com.example.enrollmentsystem.repository;


import com.example.enrollmentsystem.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}