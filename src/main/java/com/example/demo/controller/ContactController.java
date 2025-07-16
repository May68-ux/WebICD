package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.demo.dto.ContactForm;
import com.example.demo.services.application.EmailService;

import jakarta.validation.Valid;

/**
 * Controller xử lý các request liên quan đến trang liên hệ.
 */
@Controller
public class ContactController {

	@Autowired
	private EmailService emailService;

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
	@ResponseBody
	public String submitContactForm(@Valid @ModelAttribute("contactForm") ContactForm form,
			BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			return "ERROR"; // hoặc chi tiết lỗi
		}
		try {
			emailService.sendContactEmail(
					form.getEmail(), 
					form.getName(), 
					form.getSubject(), 
					form.getMessage());
			return "OK";
		} catch (Exception e) {
			return "FAILED";
		}
	}

}
