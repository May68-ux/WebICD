package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.example.demo.utils.PageVisitInterceptor;



//config count visiter
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private PageVisitInterceptor pageVisitInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(pageVisitInterceptor).addPathPatterns("/**");
    }
}


