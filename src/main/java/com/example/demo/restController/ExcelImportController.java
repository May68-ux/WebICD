package com.example.demo.restController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.services.application.ExcelImportService;
import com.example.demo.services.business.login.CustomUserDetails;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/api/import")
public class ExcelImportController {

	private static final Logger logger = LoggerFactory.getLogger(ExcelImportController.class);

	@Autowired
	private ExcelImportService excelImportService;

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/saveData")
	public ResponseEntity<String> importExcel(@RequestParam("file") MultipartFile file) {
		logger.info("Yêu cầu importExcel nhận được. Tên file: {}", file.getOriginalFilename());
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		if (!(auth.getPrincipal() instanceof CustomUserDetails cud)) {
			logger.warn("Người dùng chưa đăng nhập hoặc thông tin không hợp lệ.");
			return ResponseEntity.status(401).body("Chưa đăng nhập");
		}

		if (file.isEmpty()) {
			logger.warn("Người dùng gửi file rỗng");
			return ResponseEntity.badRequest().body("Vui lòng chọn file Excel");
		}

		logger.info("User {} đang thực hiện import Danh mục. File: {}", cud.getUsername(), file.getOriginalFilename());

		try {
			excelImportService.importDMLoaiContFromExcel(file);
			excelImportService.importDMCangFromExcel(file);
			excelImportService.importDMHangTauFromExcel(file);
			excelImportService.importDMTauFromExcel(file);
			logger.info("Import Excel thành công cho file: {}", file.getOriginalFilename());
			return ResponseEntity.ok("Import thành công!");
		} catch (Exception e) {
			logger.error("Lỗi khi import Excel: {}", e.getMessage(), e);
			return ResponseEntity.internalServerError().body("Đã xảy ra lỗi khi import dữ liệu");
		}
	}

	@PostMapping("/import-habaict")
	public ResponseEntity<String> importHaBaiCT(@RequestParam("file") MultipartFile file, HttpServletRequest request) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		if (!(auth.getPrincipal() instanceof CustomUserDetails cud)) {
			logger.warn("Người dùng chưa đăng nhập hoặc thông tin không hợp lệ.");
			return ResponseEntity.status(401).body("Chưa đăng nhập");
		}
		String ip = request.getRemoteAddr();
		logger.info("User {} (IP: {}) bắt đầu import HaBaiCT. File: {}", cud.getUsername(), ip, file.getOriginalFilename());


		try {
			excelImportService.importHaBaiCTFromExcel(file, cud.getUser(), request);
			logger.info("Import HaBaiCT thành công cho user {}", cud.getUsername());
			return ResponseEntity.ok("Import HaBaiCT thành công");
		} catch (Exception e) {
			logger.error("Lỗi khi import HaBaiCT cho user {}: {}", cud.getUsername(), e.getMessage(), e);
			return ResponseEntity.badRequest().body("Lỗi: " + e.getMessage());
		}
	}
}
