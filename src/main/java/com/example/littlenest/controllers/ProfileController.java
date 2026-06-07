package com.example.littlenest.controllers;

import com.example.littlenest.models.User;
import com.example.littlenest.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    private final UserService userService;

    public ProfileController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String showProfile(Model model, Principal principal) {
        User user = userService.findByUsername(principal.getName());
        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping
    public String saveProfile(@ModelAttribute User form, Principal principal) {
        User user = userService.findByUsername(principal.getName());
        user.setBio(form.getBio());
        user.setBudget(form.getBudget());
        user.setLocation(form.getLocation());
        user.setSleepSchedule(form.getSleepSchedule());
        user.setCleanliness(form.getCleanliness());
        user.setNoiseLevel(form.getNoiseLevel());
        user.setSmokingOk(form.getSmokingOk());
        user.setPetsOk(form.getPetsOk());
        user.setMoveInDate(form.getMoveInDate());
        user.setProfileComplete(true);
        userService.updateProfile(user);
        return "redirect:/matches";
    }
}
