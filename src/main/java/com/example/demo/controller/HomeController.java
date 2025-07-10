package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.dto.ContactForm;
import com.example.demo.dto.LegalDocument;
import com.example.demo.dto.NewsArticle;
import com.example.demo.services.application.VisitCounterService;
import com.example.demo.services.business.login.CustomUserDetails;

@Controller
public class HomeController {
	@Autowired
	private VisitCounterService visitCounterService;

	// Tạm thời lưu tin tức trong biến static (hoặc thay bằng DB)
	public static List<NewsArticle> newsList = new ArrayList<>();

	static {
		newsList.add(new NewsArticle(1L, "Bỏ tử hình với 8 tội: Người bị tuyên tử hình trước 1/7 sẽ xử lý như thế nào?",
				"03-07-2025",
				"Bỏ hình phạt tử hình với 8 tội danh, trong đó có tội tham ô, tội nhận hối lộ, tội sản xuất, buôn bán hàng giả là thuốc chữa bệnh, thuốc phòng bệnh. Bộ Công an hướng dẫn chi tiết về quy định chuyển tiếp với phạm nhân bị tuyên trước 1/7.",
				"https://vietnamnet.vn/bo-tu-hinh-voi-8-toi-nguoi-bi-tuyen-tu-hinh-truoc-1-7-se-xu-ly-nhu-the-nao-2417734.html"));
		newsList.add(new NewsArticle(2L, "Lãi suất ngân hàng hôm nay 3/7/2025 bật tăng mạnh", "03-07-2025",
				"Lãi suất ngân hàng hôm nay, 3/7/2025, thị trường không ghi nhận ngân hàng nào điều chỉnh lãi suất huy động. Trong khi đó, lãi suất liên ngân hàng bật tăng mạnh so với tuần trước.",
				"https://vietnamnet.vn/lai-suat-ngan-hang-hom-nay-3-7-2025-lai-suat-lien-ngan-hang-bat-tang-manh-2417467.html"));
	}

	@RequestMapping("Home")
	public String getHome(Model model, Authentication auth) {
		model.addAttribute("contactForm", new ContactForm());
		model.addAttribute("pageTitleKey", "page.title.home");
		model.addAttribute("currentPage", "home");

		long count = visitCounterService.getVisitCount();
		model.addAttribute("visitCount", count);

		model.addAttribute("newsList", newsList);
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

		// Đưa vào model để Thymeleaf có thể sử dụng
		model.addAttribute("currentLang", currentLang);
		System.out.println("Current locale: " + locale);
		return "contact";
	}

}
