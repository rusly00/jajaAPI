package com.example.enrollmentsystem.controller;

import com.example.enrollmentsystem.model.Course;
import com.example.enrollmentsystem.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // JSON endpoint for API calls
    @PostMapping(consumes = "application/json")
    public Course addCourseJson(@RequestBody Course course) {
        return courseService.addCourse(course);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }
}

// Separate controller for handling form submissions
@Controller
class CourseWebController {
    private final CourseService courseService;

    public CourseWebController(CourseService courseService) {
        this.courseService = courseService;
    }

    // Form submission endpoint
    @PostMapping("/api/courses")
    public String addCourseForm(@RequestParam String title,
                              @RequestParam String code,
                              @RequestParam(required = false) String description,
                              @RequestParam Integer capacity,
                              RedirectAttributes redirectAttributes) {
        try {
            Course course = new Course();
            course.setTitle(title);
            course.setCode(code);
            course.setDescription(description);
            course.setCapacity(capacity);
            
            courseService.addCourse(course);
            redirectAttributes.addFlashAttribute("message", "Course created successfully!");
            redirectAttributes.addFlashAttribute("messageType", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", "Error creating course: " + e.getMessage());
            redirectAttributes.addFlashAttribute("messageType", "error");
        }
        
        return "redirect:/";
    }
}
