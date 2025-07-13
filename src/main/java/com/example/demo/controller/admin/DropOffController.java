//package com.example.demo.controller.admin;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//import com.example.demo.model.DMHaBai;
//import com.example.demo.model.DMLogin;
//import com.example.demo.services.business.inforDropOff.DMHaBaiService;
//import com.example.demo.services.business.inforDropOff.DMKhachHangService;
//import com.example.demo.services.business.login.CustomUserDetails;
//import com.example.demo.services.business.login.DMLoginService;
//
//import jakarta.servlet.http.HttpServletRequest;
//
//@Controller
//@RequestMapping("/admin/dropoff")
//public class DropOffController {
//
//	private final DMHaBaiService haBaiService;
//	private final DMKhachHangService khachHangService;
//	private final DMLoginService loginService;
//
//	public DropOffController(DMHaBaiService haBaiService, DMKhachHangService khachHangService,
//			DMLoginService loginService) {
//		this.haBaiService = haBaiService;
//		this.khachHangService = khachHangService;
//		this.loginService = loginService;
//	}
//
//	@GetMapping
//	public String listHaBai(Model model) {
//		List<DMHaBai> list = haBaiService.findAll();
//		model.addAttribute("haBais", list);
//		return "admin/dropoff/ha_bai_list";
//	}
//
//	@GetMapping("/create")
//	public String showCreateForm(Model model) {
//		DMHaBai haBai = new DMHaBai();
//
//		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//		if (authentication != null && authentication.isAuthenticated()
//				&& authentication.getPrincipal() instanceof CustomUserDetails) {
//			CustomUserDetails cud = (CustomUserDetails) authentication.getPrincipal();
//			DMLogin currentUser = loginService.findByID(cud.getUsername()); // Đảm bảo load đầy đủ entity từ DB
//
//			haBai.setDmLogin(currentUser);
//			if (currentUser.getKhachHang() != null) {
//				haBai.setKhachHang(currentUser.getKhachHang());
//				haBai.setTenKH(currentUser.getKhachHang().getTenCT());
//			}
//		}
//
//		haBai.setNgayHT(LocalDateTime.now());
//
//		model.addAttribute("haBai", haBai);
//		return "admin/dropoff/ha_bai_form";
//	}
//
//	@PostMapping("/save")
//	public String saveHaBai(@ModelAttribute DMHaBai haBai, HttpServletRequest request) {
//		// Lấy IP client
//		String clientIp = getClientIp(request);
//		haBai.setIPClient(clientIp);
//
//		// Gán thời gian hiện tại
//		haBai.setNgayHT(LocalDateTime.now());
//
//		// Lấy người dùng đang đăng nhập
//		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//		if (authentication != null && authentication.isAuthenticated()
//				&& authentication.getPrincipal() instanceof CustomUserDetails) {
//			CustomUserDetails cud = (CustomUserDetails) authentication.getPrincipal();
//			DMLogin currentUser = loginService.findByID(cud.getUsername());
//
//			haBai.setDmLogin(currentUser);
//
//			if (currentUser.getKhachHang() != null) {
//				var kh = khachHangService.findByID(currentUser.getKhachHang().getMaKH());
//				haBai.setKhachHang(kh);
//				haBai.setTenKH(kh.getTenCT());
//			} else {
//				throw new IllegalArgumentException("Tài khoản chưa liên kết với khách hàng.");
//			}
//		} else {
//			throw new IllegalStateException("Không xác định được người dùng đăng nhập.");
//		}
//
//		// Kiểm tra: nếu ID tồn tại → cập nhật, ngược lại → tạo mới
//		if (haBai.getId() != null && haBaiService.existsById(haBai.getId())) {
//			haBaiService.update(haBai);
//		} else {
//			String newId = generateNextId(haBai.getKhachHang().getMaKH(), haBai.getNgayHT());
//			haBai.setId(newId);
//			haBaiService.create(haBai);
//		}
//
//		return "redirect:/admin/dropoff";
//	}
//
//	@GetMapping("/edit/{id}")
//	public String showEditForm(@PathVariable String id, Model model) {
//		DMHaBai haBai = haBaiService.findByID(id);
//		if (haBai == null) {
//			return "redirect:/admin/dropoff";
//		}
//
//		model.addAttribute("haBai", haBai);
//		return "admin/dropoff/ha_bai_form";
//	}
//
//	private String getClientIp(HttpServletRequest request) {
//		String ip = request.getHeader("X-Forwarded-For");
//		if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
//			ip = request.getHeader("Proxy-Client-IP");
//		}
//		if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
//			ip = request.getHeader("WL-Proxy-Client-IP");
//		}
//		if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
//			ip = request.getRemoteAddr();
//		}
//		if ("0:0:0:0:0:0:0:1".equals(ip)) {
//			ip = "127.0.0.1";
//		}
//
//		return ip;
//	}
//
//	private String generateNextId(String maKH, LocalDateTime ngayHT) {
//		String prefix = maKH + "-" + String.format("%tY%<tm", ngayHT); // yyyyMM
//		List<DMHaBai> all = haBaiService.findAll();
//
//		long maxSuffix = all.stream().map(DMHaBai::getId).filter(id -> id.startsWith(prefix))
//				.map(id -> id.substring(prefix.length() + 1)).mapToLong(s -> {
//					try {
//						return Long.parseLong(s);
//					} catch (Exception e) {
//						return 0;
//					}
//				}).max().orElse(0);
//
//		String nextSuffix = String.format("%03d", maxSuffix + 1);
//		return prefix + "-" + nextSuffix;
//	}
//
//	@GetMapping("/delete/{id}")
//	public String deleteHaBai(@PathVariable String id) {
//		DMHaBai haBai = haBaiService.findByID(id);
//		if (haBai != null) {
//			haBaiService.delete(haBai);
//		}
//		return "redirect:/admin/dropoff";
//	}
//
//}
