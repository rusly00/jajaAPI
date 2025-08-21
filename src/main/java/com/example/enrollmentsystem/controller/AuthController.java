package com.example.enrollmentsystem.controller;

import com.example.enrollmentsystem.model.User;
import com.example.enrollmentsystem.service.UserService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // JSON endpoint for API calls
    @PostMapping(value = "/register", consumes = "application/json")
    public User register(@RequestBody User user) {
        return userService.registerUser(user);
    }
}

// REST controller for user operations
@RestController
@RequestMapping("/api/users")
class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public java.util.List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}

// Separate controller for handling form submissions
@org.springframework.stereotype.Controller
class AuthWebController {
    private final UserService userService;

    public AuthWebController(UserService userService) {
        this.userService = userService;
    }

    // Form submission endpoint
    @PostMapping("/api/auth/register")
    public String registerForm(@RequestParam String username,
                             @RequestParam String email,
                             @RequestParam String password,
                             @RequestParam(required = false, defaultValue = "STUDENT") String role,
                             org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        try {
            User user = new User();
            user.setUsername(username);
            user.setEmail(email);
            user.setPassword(password);
            user.setRole(role);
            
            userService.registerUser(user);
            redirectAttributes.addFlashAttribute("message", "Student registered successfully!");
            redirectAttributes.addFlashAttribute("messageType", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", "Error registering student: " + e.getMessage());
            redirectAttributes.addFlashAttribute("messageType", "error");
        }
        
        return "redirect:/";
    }
}
