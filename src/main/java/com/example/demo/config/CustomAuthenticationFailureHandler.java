package com.example.demo.config;

import java.io.IOException;

import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomAuthenticationFailureHandler implements AuthenticationFailureHandler {

    private RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
                                        AuthenticationException exception) throws IOException {

        String redirectUrl = "/login?error";

        if (exception instanceof LockedException) {
            redirectUrl = "/login?locked";  // Nếu tài khoản bị khóa
        } else if (exception instanceof DisabledException) {
            redirectUrl = "/login?disabled";  // Nếu tài khoản bị vô hiệu hóa
        } else if (exception instanceof CredentialsExpiredException) {
            redirectUrl = "/login?expired";  // Nếu mật khẩu hết hạn
        }

        redirectStrategy.sendRedirect(request, response, redirectUrl);
    }
}

