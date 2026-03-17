package com.asset.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    // ✅ LOGIN API
    @PostMapping("/login")
    public String login(@RequestParam String username,
            @RequestParam String password) {

        if (username.equals("admin") && password.equals("admin123")) {
            return "Login Successful";
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }

    // ✅ LOGOUT API
    @PostMapping("/logout")
    public String logout() {
        return "Logged out successfully";
    }
}