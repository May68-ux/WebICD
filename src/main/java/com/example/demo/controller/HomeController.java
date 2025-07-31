package com.example.demo.controller;

import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.dto.ContactForm;
import com.example.demo.dto.LegalDocument;
import com.example.demo.services.application.VisitCounterService;
import com.example.demo.services.business.login.CustomUserDetails;

@Controller
public class HomeController {
	@Autowired
	private VisitCounterService visitCounterService;

	@GetMapping("")
	public String getIndex() {
		return "redirect:/Home";
	}

	@RequestMapping("Home")
	public String getHome(Model model, Authentication auth) {
		model.addAttribute("contactForm", new ContactForm());
		model.addAttribute("pageTitleKey", "page.title.home");
		model.addAttribute("currentPage", "home");

		long count = visitCounterService.getVisitCount();
		model.addAttribute("visitCount", count);

		if (auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof CustomUserDetails) {
			CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
			model.addAttribute("currentUser", userDetails.getUser());
		}
		return "index";
	}

	@RequestMapping("legal-documents")
	public String getLegalDoc(Model model) {
		model.addAttribute("currentPage", "legal-document");
		List<LegalDocument> legalDocs = List.of(
				new LegalDocument("39/2018/TT-BTC", "20-04-2018", "legal.mof", "legal.doc1.summary"),
				new LegalDocument("68/2016/NĐ-CP", "01-07-2016", "legal.gov", "legal.doc2.summary"));
		model.addAttribute("legalDocs", legalDocs);
		return "legal-documents";
	}

	@RequestMapping("About")
	public String getAbout(Model model) {

		model.addAttribute("currentPage", "about");
		model.addAttribute("pageTitleKey", "page.title.about");
		return "about";
	}

	@RequestMapping("Service")
	public String getService(Model model) {
		model.addAttribute("currentPage", "service");
		model.addAttribute("pageTitleKey", "page.title.service");
		return "service";
	}

	@RequestMapping("contact")
	public String getContact(Locale locale, Model model) {

		String currentLang = locale.getLanguage();
		model.addAttribute("currentLang", currentLang);
		return "contact";
	}

}
