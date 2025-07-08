package com.example.demo.services.application;

import java.util.Properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	@Value("${app.mail.username}")
	private String username;

	@Value("${app.mail.password}")
	private String password;

	public void sendContactEmail(String fromEmail, String name, String subject, String message) {
		JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

		mailSender.setHost("smtp.gmail.com");
		mailSender.setPort(587);
		mailSender.setUsername(username);
		mailSender.setPassword(password);

		Properties props = mailSender.getJavaMailProperties();
		props.put("mail.transport.protocol", "smtp");
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.starttls.required", "true");
		props.put("mail.debug", "false");

		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo("nguyenletran190904@gmail.com");  // người nhận
		mailMessage.setSubject("Contact form: " + subject);

		String content = "From: " + name + " <" + fromEmail + ">\n\n" + message;
		mailMessage.setText(content);

		// From bắt buộc phải là tài khoản SMTP đã đăng nhập
		mailMessage.setFrom(username);

		// Đặt Reply-To là email người gửi để khi người nhận trả lời thì sẽ gửi tới người gửi thực
		mailMessage.setReplyTo(fromEmail);




		mailSender.send(mailMessage);
	}
}
