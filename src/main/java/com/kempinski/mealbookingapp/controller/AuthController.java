package com.kempinski.mealbookingapp.controller;

import com.kempinski.mealbookingapp.entity.User;
import com.kempinski.mealbookingapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // SIGNUP PAGE
    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    // REGISTER USER
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");

        userService.saveUser(user);

        return "redirect:/login";
    }

    // LOGIN PAGE (🔴 THIS WAS MISSING)
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // ADMIN PAGE
    @GetMapping("/admin")
    public String adminPage() {
        return "admin";
    }

    // USER DASHBOARD
    @GetMapping("/dashboard")
    public String userDashboard() {
        return "userdashboard";
    }
}