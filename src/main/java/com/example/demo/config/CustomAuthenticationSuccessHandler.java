package com.example.demo.config;


import java.io.IOException;
import java.util.Collection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {
        
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        
        boolean isAdmin = authorities.stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN") 
                               || auth.getAuthority().equals("ROLE_ADMIN_LIMITED"));
        
        if (isAdmin) {
            // Redirect tới trang admin
            response.sendRedirect(request.getContextPath() + "/admin/home");
        } else {
            // Redirect mặc định các role khác
            response.sendRedirect(request.getContextPath() + "/customer/habaict");
        }
    }
}
