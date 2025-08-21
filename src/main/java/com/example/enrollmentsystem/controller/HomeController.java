package com.example.enrollmentsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {
    
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "UP");
        status.put("service", "Course Enrollment System");
        return status;
    }
}

// Web controller for HTML views
@Controller
class WebViewController {
    private final com.example.enrollmentsystem.service.CourseService courseService;

    public WebViewController(com.example.enrollmentsystem.service.CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public String viewCourses(org.springframework.ui.Model model) {
        // For now, redirect to a simple HTML page that will fetch and display courses
        model.addAttribute("courses", courseService.getAllCourses());
        return "redirect:/courses.html";
    }
}
