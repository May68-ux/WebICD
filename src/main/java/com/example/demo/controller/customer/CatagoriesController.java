package com.example.demo.controller.customer;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.services.business.dropOffRegistration.DMCangService;
import com.example.demo.services.business.dropOffRegistration.DMHangTauService;
import com.example.demo.services.business.dropOffRegistration.DMLoaiContService;
import com.example.demo.services.business.dropOffRegistration.DMTauService;

import jakarta.servlet.http.HttpServletRequest;

import com.example.demo.model.DMCang;
import com.example.demo.model.DMTau;

@Controller
@RequestMapping("/customer")
public class CatagoriesController {
	private DMCangService cangService;
	private DMTauService tauService;
	private DMHangTauService hangTauService;
	private DMLoaiContService loaiContService;

	public CatagoriesController(DMCangService cangService, DMTauService tauService, DMHangTauService hangTauService,
			DMLoaiContService loaiContService) {
		this.cangService = cangService;
		this.tauService = tauService;
		this.hangTauService = hangTauService;
		this.loaiContService = loaiContService;
	}

	@GetMapping("/cang")
	public String listCang(@RequestParam(name = "keyword", required = false) String keyword, Model model,
			HttpServletRequest request) {
		List<DMCang> list;

		if (keyword != null && !keyword.trim().isEmpty()) {
			// Tìm kiếm trên toàn bộ DB, không giới hạn 10 record
			list = cangService.searchByKeyword(keyword.trim());
		} else {
			// Chỉ lấy 10 bản ghi khi không tìm kiếm
			list = cangService.findTop10ByOrderByMaCangAsc();
		}

		model.addAttribute("items", list);
		model.addAttribute("keyword", keyword);
		// Nếu là AJAX → trả về fragment
		if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
			return "customer/catagories/listCang :: content";
		}

		return "redirect:/customer/habaict";
	}

	@GetMapping("/tau")
	public String listTau(@RequestParam(name = "keyword", required = false) String keyword, Model model,
			HttpServletRequest request) {

		List<DMTau> list;

		if (keyword != null && !keyword.trim().isEmpty()) {
			list = tauService.searchByKeyword(keyword.trim());
		} else {
			list = tauService.findTop10ByOrderByMaTauAsc();
		}

		model.addAttribute("items", list);
		model.addAttribute("keyword", keyword);
		// Nếu là AJAX → trả về fragment
		if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
			return "customer/catagories/listTau :: content";
		}

		return "redirect:/customer/habaict";
	}

	@GetMapping("/hang-tau")
	public String listHangTau(Model model, HttpServletRequest request) {
		model.addAttribute("items", hangTauService.findAll());
		// Nếu là AJAX → trả về fragment
		if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
			return "customer/catagories/listHangTau :: content";
		}

		return "redirect:/customer/habaict";
	}

	@GetMapping("/loai-cont")
	public String listLoaiCont(Model model, HttpServletRequest request) {
		model.addAttribute("items", loaiContService.findAll());
		// Nếu là AJAX → trả về fragment
		if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
			return "customer/catagories/listLoaiCont :: content";
		}

		return "redirect:/customer/habaict";
	}

}
