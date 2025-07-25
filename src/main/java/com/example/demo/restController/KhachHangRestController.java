package com.example.demo.restController;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.DMKhachHang;
import com.example.demo.services.business.inforDropOff.DMKhachHangService;

@RestController
@RequestMapping("/api/admin/customers")
public class KhachHangRestController {

	private final DMKhachHangService khachHangService;

	public KhachHangRestController(DMKhachHangService khachHangService) {
		this.khachHangService = khachHangService;
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public List<DMKhachHang> getAllKhachHangs() {
		return khachHangService.findAll();
	}
}
