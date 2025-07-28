package com.example.demo.controller.customer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.services.business.dropOffRegistration.DMCangService;
import com.example.demo.services.business.dropOffRegistration.DMHangTauService;
import com.example.demo.services.business.dropOffRegistration.DMLoaiContService;
import com.example.demo.services.business.dropOffRegistration.DMTauService;
import com.example.demo.services.business.inforDropOff.HaBaiCTService;
import com.example.demo.services.business.login.CustomUserDetails;

import jakarta.servlet.http.HttpServletRequest;

import com.example.demo.model.DMCang;
import com.example.demo.model.DMTau;
import com.example.demo.model.HaBaiCT;

@Controller
@RequestMapping("/customer")
public class CatagoriesController {
	private DMCangService cangService;
	private DMTauService tauService;
	private DMHangTauService hangTauService;
	private DMLoaiContService loaiContService;
	private HaBaiCTService haBaiCTService;

	

	public CatagoriesController(DMCangService cangService, DMTauService tauService, DMHangTauService hangTauService,
			DMLoaiContService loaiContService, HaBaiCTService haBaiCTService) {
		this.cangService = cangService;
		this.tauService = tauService;
		this.hangTauService = hangTauService;
		this.loaiContService = loaiContService;
		this.haBaiCTService = haBaiCTService;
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

	@GetMapping("/list-fragment")
	public String listHaBaiCT(Model model, HttpServletRequest request) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (!(auth.getPrincipal() instanceof CustomUserDetails cud)) {
			return "redirect:/login";
		}

		if (cud.getUser() == null || cud.getUser().getKhachHang() == null) {
			throw new IllegalStateException("Người dùng chưa đăng nhập hoặc không có Khách hàng liên kết");
		}

		String maKH = cud.getUser().getKhachHang().getMaKH();
		List<HaBaiCT> all = haBaiCTService.findByKhachHangMaKH(maKH);
		if (all == null)
			all = new ArrayList<>();

		// Lọc ra bản ghi chưa bị xóa (deleted == false hoặc null)
		List<HaBaiCT> filteredList = all.stream().filter(Objects::nonNull)
				.filter(item -> item.getDeleted() == null || !item.getDeleted()) // thêm điều kiện lọc deleted
				.toList();

		List<HaBaiCT> daHaBai = filteredList.stream().filter(item -> Boolean.TRUE.equals(item.getDaGetin())).toList();

		List<HaBaiCT> chuaHaBai = filteredList.stream().filter(item -> !Boolean.TRUE.equals(item.getDaGetin()))
				.toList();

		model.addAttribute("daHaBaiList", daHaBai);
		model.addAttribute("chuaHaBaiList", chuaHaBai);
		// Nếu là AJAX → trả về fragment
		if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
			return "customer/catagories/listHaBaiCT :: content";
		}

		return "redirect:/customer/habaict";
	}

}
