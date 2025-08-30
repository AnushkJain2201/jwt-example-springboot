package com.anushk.jwtexample.controllers;

import com.anushk.jwtexample.entities.User;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @GetMapping("/hello")
    public String hello(@AuthenticationPrincipal User user) {
        return "Hello from admin " + user.getEmail();
    }
}
