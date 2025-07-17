package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContactForm {

	@NotBlank(message = "Name is required")
	private String name;

	@NotBlank(message = "Email is required")
	@Email(message = "Email is invalid")
	private String email;

	@NotBlank(message = "Subject is required")
	@Size(max = 100)
	private String subject;

	@NotBlank(message = "Message is required")
	@Size(max = 500)
	private String message;

//	@NotBlank(message = "reCAPTCHA response is required")
//	private String captchaResponse;

}
