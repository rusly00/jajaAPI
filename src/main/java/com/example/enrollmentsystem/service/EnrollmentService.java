package com.example.enrollmentsystem.service;

import com.example.enrollmentsystem.model.Enrollment;
import com.example.enrollmentsystem.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment enrollStudent(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    public void dropEnrollment(Long id) {
        enrollmentRepository.deleteById(id);
    }

    public java.util.List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }
}
