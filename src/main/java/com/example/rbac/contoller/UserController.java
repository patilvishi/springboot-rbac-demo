package com.example.rbac.controller;

import com.example.rbac.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/user/profile")
    public String userProfile() {
        return "Welcome, User! You can access your profile.";
    }

    @GetMapping("/public/info")
    public String publicInfo() {
        return "This is a public endpoint accessible by anyone!";
    }
}
