package com.example.demo.controller;

import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.demo.dto.ContactForm;
import com.example.demo.services.application.EmailService;
import com.example.demo.services.application.RecaptchaService;

import jakarta.validation.Valid;

/**
 * Controller xử lý các request liên quan đến trang liên hệ.
 */
@Controller
public class ContactController {

	@Autowired
	private EmailService emailService;

	@Autowired
	private RecaptchaService recaptchaService;

	/**
	 * Hiển thị trang liên hệ.
	 *
	 * @param model đối tượng model để gán dữ liệu ra view
	 * @return tên file Thymeleaf hiển thị
	 */
	@GetMapping("/contact")
	public String showContactPage(Model model) {
		model.addAttribute("contactForm", new ContactForm());
		return "contact"; // tên file thymeleaf contact.html
	}

	/**
	 * Xử lý form liên hệ được gửi từ người dùng.
	 *
	 * @param form          dữ liệu form đã bind
	 * @param bindingResult kiểm tra validate
	 * @param model         model trả về view nếu có lỗi
	 * @return view hoặc redirect nếu thành công
	 */
	@PostMapping("/contact")
	public ResponseEntity<String> handleContactForm(@RequestParam("g-recaptcha-response") String recaptchaResponse,
			@ModelAttribute("contactForm") ContactForm form, BindingResult bindingResult) throws JSONException {
		if (bindingResult.hasErrors()) {
			return ResponseEntity.badRequest().body("Validation failed: " + bindingResult.toString());
		}

		// Kiểm tra reCAPTCHA
		boolean isCaptchaValid = recaptchaService.verifyCaptcha(recaptchaResponse);
		if (!isCaptchaValid) {
			return ResponseEntity.status(400).body("reCAPTCHA validation failed");
		}

		// Kiểm tra form validation
		if (form.getName() == null || form.getEmail() == null || form.getSubject() == null
				|| form.getMessage() == null) {
			return ResponseEntity.status(400).body("Form fields are missing");
		}

		try {
			// Gửi email
			emailService.sendContactEmail(form.getEmail(), form.getName(), form.getSubject(), form.getMessage());
			return ResponseEntity.ok("OK"); // Gửi phản hồi "OK" nếu gửi email thành công
		} catch (Exception e) {
			e.printStackTrace(); // In lỗi chi tiết cho việc debug
			return ResponseEntity.status(500).body("FAILED"); // Gửi phản hồi "FAILED" nếu có lỗi
		}
	}

}
