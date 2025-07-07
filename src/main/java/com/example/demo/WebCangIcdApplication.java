package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


//import jakarta.annotation.PostConstruct;

@EnableScheduling
@SpringBootApplication()
public class WebCangIcdApplication {

	public static void main(String[] args) {
		SpringApplication.run(WebCangIcdApplication.class, args);
	}
	
//	@PostConstruct
//	public void checkMailEnv() {
//	    System.out.println("MAIL_USERNAME = " + System.getenv("MAIL_USERNAME"));
//	    System.out.println("MAIL_PASSWORD = " + System.getenv("MAIL_PASSWORD"));
//	}


}
