package com.example.demo.restController;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.DMLogin;
import com.example.demo.services.business.login.CustomUserDetails;

@RestController
public class LoginSessionController {

    @GetMapping("/api/current-user")
    public DMLogin getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof CustomUserDetails) {
            CustomUserDetails cud = (CustomUserDetails) auth.getPrincipal();
            return cud.getUser();
        }
        return null;
    }
}

