package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.example.demo.config.JwtProperties;

@EnableScheduling
@SpringBootApplication()
@EnableConfigurationProperties(JwtProperties.class)
public class WebCangIcdApplication {
	public static void main(String[] args) {
		SpringApplication.run(WebCangIcdApplication.class, args);
	}
}