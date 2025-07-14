package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.services.application.NewsService;

@Controller
public class NewsController {

	private final NewsService newsService;

	public NewsController(NewsService newsService) {
		this.newsService = newsService;
	}

	@GetMapping("/news")
	public String getNewsPage(Model model) {
		model.addAttribute("newsList", newsService.getAllNews());
		model.addAttribute("currentPage", "news");
		model.addAttribute("pageTitleKey", "page.title.news");
		return "news"; // tương ứng file resources/templates/news.html
	}
}
