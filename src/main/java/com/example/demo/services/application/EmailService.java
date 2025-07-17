package com.example.demo.services.application;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	private final JavaMailSender mailSender;

	@Value("${app.mail.username}")
	private String username;

	public EmailService(JavaMailSender mailSender) {
		this.mailSender = mailSender;

	}

//	public String sendContactEmail(String fromEmail, String name, String subject, String message) {
//
//		SimpleMailMessage mailMessage = new SimpleMailMessage();
//		mailMessage.setTo("nguyenletran190904@gmail.com");
//		mailMessage.setSubject("Contact form: " + subject);
//
//		String content = "From: " + name + " <" + fromEmail + ">\n\n" + message;
//		mailMessage.setText(content);
//
//		mailMessage.setFrom(username);
//		mailMessage.setReplyTo(fromEmail);
//
//		mailSender.send(mailMessage);
//		return "OK"; // Email đã được gửi thành công
//	}

	public String sendContactEmail(String fromEmail, String name, String subject, String message) {
		try {
			SimpleMailMessage mailMessage = new SimpleMailMessage();
			mailMessage.setTo("nguyenletran190904@gmail.com");
			mailMessage.setSubject("Contact form: " + subject);

			String content = "From: " + name + " <" + fromEmail + ">\n\n" + message;
			mailMessage.setText(content);

			mailMessage.setFrom(username);
			mailMessage.setReplyTo(fromEmail);

			mailSender.send(mailMessage);
			return "OK"; // Nếu gửi email thành công, trả về "OK"
		} catch (Exception e) {
			e.printStackTrace(); // In lỗi ra để dễ debug
			return "FAILED"; // Nếu có lỗi, trả về "FAILED"
		}
	}

}
