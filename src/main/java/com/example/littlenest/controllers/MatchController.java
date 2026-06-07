package com.example.littlenest.controllers;

import com.example.littlenest.models.User;
import com.example.littlenest.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.List;

@Controller
public class MatchController {

    private final UserService userService;

    public MatchController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/matches")
    public String matches(Model model, Principal principal) {
        User user = userService.findByUsername(principal.getName());
        if (!user.isProfileComplete()) return "redirect:/profile";
        List<UserService.UserMatch> matches = userService.findMatches(user);
        model.addAttribute("user", user);
        model.addAttribute("matches", matches);
        return "matches";
    }
}
