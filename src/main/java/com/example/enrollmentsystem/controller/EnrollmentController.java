package com.example.enrollmentsystem.controller;

import com.example.enrollmentsystem.model.Enrollment;
import com.example.enrollmentsystem.service.EnrollmentService;
import com.example.enrollmentsystem.service.CourseService;
import com.example.enrollmentsystem.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public java.util.List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    // JSON endpoint for API calls
    @PostMapping(consumes = "application/json")
    public Enrollment enroll(@RequestBody Enrollment enrollment) {
        return enrollmentService.enrollStudent(enrollment);
    }

    @DeleteMapping("/{id}")
    public void dropEnrollment(@PathVariable Long id) {
        enrollmentService.dropEnrollment(id);
    }
}

// Separate controller for handling form submissions
@Controller
class EnrollmentWebController {
    private final EnrollmentService enrollmentService;
    private final CourseService courseService;
    private final UserService userService;

    public EnrollmentWebController(EnrollmentService enrollmentService, 
                                 CourseService courseService,
                                 UserService userService) {
        this.enrollmentService = enrollmentService;
        this.courseService = courseService;
        this.userService = userService;
    }

    // Form submission endpoint
    @PostMapping("/api/enrollments")
    public String enrollStudent(@RequestParam Long studentId,
                               @RequestParam Long courseId,
                               RedirectAttributes redirectAttributes) {
        try {
            Enrollment enrollment = new Enrollment();
            enrollment.setStudent(userService.findById(studentId));
            enrollment.setCourse(courseService.findById(courseId));
            
            enrollmentService.enrollStudent(enrollment);
            redirectAttributes.addFlashAttribute("message", "Student enrolled successfully!");
            redirectAttributes.addFlashAttribute("messageType", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", "Error enrolling student: " + e.getMessage());
            redirectAttributes.addFlashAttribute("messageType", "error");
        }
        
        return "redirect:/";
    }
}
