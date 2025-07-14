package com.example.demo.restController;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.services.application.ExcelImportService;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.example.demo.services.business.login.CustomUserDetails;

@RestController
@RequestMapping("/api/import")
public class ExcelImportController {

	@Autowired
	private ExcelImportService excelImportService;

	@PostMapping("/saveData")
	public ResponseEntity<String> importExcel(@RequestParam("file") MultipartFile file) {
		if (file.isEmpty()) {
			return ResponseEntity.badRequest().body("Vui lòng chọn file Excel");
		}

		excelImportService.importDMLoaiContFromExcel(file);
		excelImportService.importDMCangFromExcel(file);
		excelImportService.importDMHangTauFromExcel(file);
		excelImportService.importDMTauFromExcel(file);
		return ResponseEntity.ok("Import thành công!");
	}

	@PostMapping("/import-habaict")
	public ResponseEntity<String> importHaBaiCT(@RequestParam("file") MultipartFile file) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (!(auth.getPrincipal() instanceof CustomUserDetails cud)) {
			return ResponseEntity.status(401).body("Chưa đăng nhập");
		}

		try {
			excelImportService.importHaBaiCTFromExcel(file, cud.getUser());
			return ResponseEntity.ok("Import HaBaiCT thành công");
		} catch (Exception e) {
			return ResponseEntity.badRequest().body("Lỗi: " + e.getMessage());
		}
	}

}
