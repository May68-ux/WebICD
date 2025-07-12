package com.example.demo.controller.customer;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.*;
import com.example.demo.model.id.HaBaiCT_Key;
import com.example.demo.services.business.dropOffRegistration.DMCangService;
import com.example.demo.services.business.dropOffRegistration.DMHangTauService;
import com.example.demo.services.business.dropOffRegistration.DMLoaiContService;
import com.example.demo.services.business.dropOffRegistration.DMTauService;
import com.example.demo.services.business.inforDropOff.*;
import com.example.demo.services.business.login.CustomUserDetails;
import com.example.demo.services.business.login.DMLoginService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/customer/habaict")
public class CustomerHaBaiCTController {

	private final HaBaiCTService haBaiCTService;
	private final DMHaBaiService haBaiService;
	private final DMLoginService loginService;
	private final DMKhachHangService khachHangService;
	private final DMLoaiContService loaiContService;
	private final DMHangTauService hangTauService;
	private final DMTauService tauService;
	private final DMCangService cangService;

	public CustomerHaBaiCTController(HaBaiCTService haBaiCTService, DMHaBaiService haBaiService,
			DMLoginService loginService, DMKhachHangService khachHangService, DMLoaiContService loaiContService,
			DMHangTauService hangTauService, DMTauService tauService, DMCangService cangService) {
		super();
		this.haBaiCTService = haBaiCTService;
		this.haBaiService = haBaiService;
		this.loginService = loginService;
		this.khachHangService = khachHangService;
		this.loaiContService = loaiContService;
		this.hangTauService = hangTauService;
		this.tauService = tauService;
		this.cangService = cangService;
	}

	@GetMapping
	public String listHaBaiCT(Model model) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (!(auth.getPrincipal() instanceof CustomUserDetails cud)) {
			return "redirect:/login";
		}
		if (cud.getUser() == null || cud.getUser().getKhachHang() == null) {
		    // Có thể redirect đến trang lỗi hoặc báo lỗi
		    throw new IllegalStateException("Người dùng chưa đăng nhập hoặc không có Khách hàng liên kết");
		    
		    
		}
		String maKH = cud.getUser().getKhachHang().getMaKH();
		List<HaBaiCT> all = haBaiCTService.findByKhachHangMaKH(maKH);

		if (all == null) {
			all = new ArrayList<>();
		}

		// Loại bỏ phần tử null
		List<HaBaiCT> filteredList = all.stream().filter(Objects::nonNull).toList();

		List<HaBaiCT> daHaBai = filteredList.stream().filter(item -> Boolean.TRUE.equals(item.getDaGetin())).toList();

		List<HaBaiCT> chuaHaBai = filteredList.stream().filter(item -> !Boolean.TRUE.equals(item.getDaGetin()))
				.toList();

		model.addAttribute("daHaBaiList", daHaBai);
		model.addAttribute("chuaHaBaiList", chuaHaBai);

		return "customer/habaict/list";
	}

	@GetMapping("/create")
	public String showCreateForm(Model model) {
		model.addAttribute("haBaiCT", new HaBaiCT());

		model.addAttribute("loaiContList", loaiContService.findAll());
		model.addAttribute("hangTauList", hangTauService.findAll());
		model.addAttribute("tauList", tauService.findAll());
		model.addAttribute("cangList", cangService.findAll());

		return "customer/habaict/form";
	}

//	@PostMapping("/save")
//	public String save(@ModelAttribute HaBaiCT haBaiCT, HttpServletRequest request) {
//		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//		if (!(authentication.getPrincipal() instanceof CustomUserDetails cud)) {
//			throw new IllegalStateException("Không xác định được người dùng đăng nhập.");
//		}
//
//		DMLogin currentUser = loginService.findByID(cud.getUsername());
//
//		// 1. Kiểm tra hoặc tạo mới HaBai
//		DMHaBai haBai;
//		if (haBaiCT.getId() != null && haBaiService.existsById(haBaiCT.getId())) {
//			haBai = haBaiService.findByID(haBaiCT.getId());
//		} else {
//			haBai = new DMHaBai();
//			haBai.setNgayHT(LocalDateTime.now());
//			haBai.setIPClient(getClientIp(request));
//			haBai.setDmLogin(currentUser);
//
//			if (currentUser.getKhachHang() != null) {
//				var kh = khachHangService.findByID(currentUser.getKhachHang().getMaKH());
//				haBai.setKhachHang(kh);
//				haBai.setTenKH(kh.getTenCT());
//				haBai.setTrangThai(true); // tránh null
//				String newId = generateNextId(kh.getMaKH(), haBai.getNgayHT());
//				haBai.setId(newId);
//				haBaiService.create(haBai);
//			} else {
//				throw new IllegalArgumentException("Tài khoản chưa liên kết với khách hàng.");
//			}
//		}
//
//		// 2. Gán lại id và các trường cần thiết
//		haBaiCT.setId(haBai.getId());
////		haBaiCT.setNgayHa(LocalDateTime.now());
////		haBaiCT.setIdNhap(currentUser.getUserName());
////		haBaiCT.setDaGetin(false);
//
//		// 3. Lưu HaBaiCT
//		HaBaiCT_Key key = new HaBaiCT_Key(haBaiCT.getId(), haBaiCT.getSoCont());
//		if (haBaiCTService.existsById(key)) {
//			haBaiCTService.update(haBaiCT);
//		} else {
//			haBaiCTService.create(haBaiCT);
//		}
//
//		return "redirect:/customer/habaict";
//	}

	@PostMapping("/save")
	public String save(@ModelAttribute HaBaiCT haBaiCT, HttpServletRequest request) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (!(authentication.getPrincipal() instanceof CustomUserDetails cud)) {
			throw new IllegalStateException("Không xác định được người dùng đăng nhập.");
		}

		DMLogin currentUser = loginService.findByID(cud.getUsername());

		// 1. Kiểm tra hoặc tạo mới HaBai
		DMHaBai haBai;
		if (haBaiCT.getId() != null && haBaiService.existsById(haBaiCT.getId())) {
			haBai = haBaiService.findByID(haBaiCT.getId());
		} else {
			haBai = new DMHaBai();
			haBai.setNgayHT(LocalDateTime.now());
			haBai.setIPClient(getClientIp(request));
			haBai.setDmLogin(currentUser);

			if (currentUser.getKhachHang() != null) {
				var kh = khachHangService.findByID(currentUser.getKhachHang().getMaKH());
				haBai.setKhachHang(kh);
				haBai.setTenKH(kh.getTenCT());
				haBai.setTrangThai(true); // tránh null
				String newId = generateNextId(kh.getMaKH(), haBai.getNgayHT());
				haBai.setId(newId);
				haBaiService.create(haBai);
			} else {
				throw new IllegalArgumentException("Tài khoản chưa liên kết với khách hàng.");
			}
		}

		// 2. Gán lại id HaBai cho HaBaiCT
		haBaiCT.setId(haBai.getId());

		// 3. Xác định khóa chính HaBaiCT
		HaBaiCT_Key key = new HaBaiCT_Key(haBaiCT.getId(), haBaiCT.getSoCont());

		// 4. Kiểm tra tồn tại để quyết định update hay create
		if (haBaiCTService.existsById(key)) {
			haBaiCTService.update(haBaiCT);
		} else {
			haBaiCTService.create(haBaiCT);
		}

		return "redirect:/customer/habaict";
	}

	@GetMapping("/edit/{id}/{soCont}")
	public String edit(@PathVariable String id, @PathVariable String soCont, Model model) {
		HaBaiCT_Key key = new HaBaiCT_Key(id, soCont);
		HaBaiCT item = haBaiCTService.findByID(key);

		if (item == null) {
			return "redirect:/customer/habaict?error=notfound";
		}
		if (Boolean.TRUE.equals(item.getDaGetin())) {
			return "redirect:/customer/habaict?error=locked";
		}

		model.addAttribute("haBaiCT", item);
		model.addAttribute("loaiContList", loaiContService.findAll());
		model.addAttribute("hangTauList", hangTauService.findAll());
		model.addAttribute("tauList", tauService.findAll());
		model.addAttribute("cangList", cangService.findAll());

		return "customer/habaict/form";
	}

	@GetMapping("/delete/{id}/{soCont}")
	public String delete(@PathVariable String id, @PathVariable String soCont) {
		HaBaiCT_Key key = new HaBaiCT_Key(id, soCont);
		HaBaiCT item = haBaiCTService.findByID(key);
		if (item == null) {
			return "redirect:/customer/habaict?error=notfound";
		}
		if (Boolean.TRUE.equals(item.getDaGetin())) {
			return "redirect:/customer/habaict?error=locked";
		}

		haBaiCTService.delete(item);
		return "redirect:/customer/habaict";
	}

	@GetMapping("/print/{id}/{soCont}")
	public String print(@PathVariable String id, @PathVariable String soCont, Model model) {
		HaBaiCT_Key key = new HaBaiCT_Key(id, soCont);
		HaBaiCT item = haBaiCTService.findByID(key);
		model.addAttribute("item", item);

		// Lấy người dùng đang đăng nhập
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth.getPrincipal() instanceof CustomUserDetails cud) {
			DMLogin currentUser = cud.getUser();
			if (currentUser.getKhachHang() != null) {
				String tenCT = currentUser.getKhachHang().getTenCT();
				String maKH = currentUser.getKhachHang().getMaKH();

				model.addAttribute("chuHang", tenCT);
				model.addAttribute("chuHangID", maKH);
			} else {
				model.addAttribute("chuHang", "(Không xác định)");
				model.addAttribute("chuHangID", "(Không xác định)");
			}
		} else {
			model.addAttribute("chuHang", "(Chưa đăng nhập)");
			model.addAttribute("chuHangID", "(Chưa đăng nhập)");
		}

		return "customer/habaict/print";
	}

	private String getClientIp(HttpServletRequest request) {
		String ip = request.getHeader("X-Forwarded-For");
		if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getRemoteAddr();
		}
		return ip.equals("0:0:0:0:0:0:0:1") ? "127.0.0.1" : ip;
	}

	private String generateNextId(String maKH, LocalDateTime ngayHT) {
		String prefix = maKH + "-" + String.format("%tY%<tm", ngayHT); // yyyyMM
		List<DMHaBai> all = haBaiService.findAll();
		if (all == null) {
			all = new ArrayList<>();
		}
		long maxSuffix = all.stream().filter(Objects::nonNull).map(DMHaBai::getId).filter(Objects::nonNull)
				.filter(id -> id.startsWith(prefix)).map(id -> id.substring(prefix.length() + 1)).mapToLong(s -> {
					try {
						return Long.parseLong(s);
					} catch (Exception e) {
						return 0;
					}
				}).max().orElse(0);

		String nextSuffix = String.format("%03d", maxSuffix + 1);
		return prefix + "-" + nextSuffix;
	}
	
	
	
}
