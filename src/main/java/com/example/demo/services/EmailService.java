package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendContactEmail(String fromEmail, String name, String subject, String message) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo("nguyenletran190904@gmail.com"); // email nhận mail contact
        mailMessage.setSubject("Contact form: " + subject);
        
        String content = "From: " + name + " <" + fromEmail + ">\n\n" + message;
        mailMessage.setText(content);

        mailMessage.setFrom(fromEmail);

        mailSender.send(mailMessage);
    }
}

