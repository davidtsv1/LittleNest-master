package com.example.littlenest.controllers;

import com.example.littlenest.models.User;
import com.example.littlenest.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/register")
public class RegisterController {

    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User()); // Create empty user for form binding
        return "register"; // Maps to src/main/resources/templates/register.html
    }

    @PostMapping
    public String registerUser(@ModelAttribute User user, Model model) {
        userService.saveUser(user);
        model.addAttribute("message", "Registration successful!");
        return "redirect:/login"; // Redirect to login page after registration
    }
}
