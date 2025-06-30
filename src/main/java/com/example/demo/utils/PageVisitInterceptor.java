package com.example.demo.utils;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.example.demo.services.VisitCounterService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class PageVisitInterceptor implements HandlerInterceptor {

    @Autowired
    private VisitCounterService visitCounterService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String path = request.getRequestURI();

        // Chỉ đếm khi truy cập trang chủ "/"
        if ("/Home".equals(path)) {
            visitCounterService.incrementAndGet(path);
        }

        return true;
    }
}

