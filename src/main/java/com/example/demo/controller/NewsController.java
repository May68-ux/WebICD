package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.model.NewsArticle;

@Controller
public class NewsController {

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

	@GetMapping("/news")
	public String getNewsPage(Model model) {
		model.addAttribute("newsList", newsList);
		model.addAttribute("currentPage", "news");
		model.addAttribute("pageTitleKey", "page.title.news");
		return "news";
	}

}
