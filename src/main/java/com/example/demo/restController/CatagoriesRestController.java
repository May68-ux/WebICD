package com.example.demo.restController;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.services.business.dropOffRegistration.DMCangService;
import com.example.demo.services.business.dropOffRegistration.DMHangTauService;
import com.example.demo.services.business.dropOffRegistration.DMLoaiContService;
import com.example.demo.services.business.dropOffRegistration.DMTauService;
import com.example.demo.model.DMCang;
import com.example.demo.model.DMHangTau;
import com.example.demo.model.DMLoaiCont;
import com.example.demo.model.DMTau;

@RestController
public class CatagoriesRestController {
	private DMTauService tauService;
	private DMCangService cangService;
	private DMHangTauService hangTauService;
	private DMLoaiContService loaiContService;

	public CatagoriesRestController(DMTauService tauService, DMCangService cangService, DMHangTauService hangTauService,
			DMLoaiContService loaiContService) {
		this.tauService = tauService;
		this.cangService = cangService;
		this.hangTauService = hangTauService;
		this.loaiContService = loaiContService;
	}

	/* Hang Tau */
	@GetMapping("/api/hangtau")
	public List<DMHangTau> getAllHangTaus() {
		return hangTauService.findAll();
	}

	@GetMapping("/api/hangtau/{id}")
	public ResponseEntity<DMHangTau> getHangTau(@PathVariable String id) {
		DMHangTau hangtau = hangTauService.findByID(id);
		if (hangtau == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(hangtau);
	}

	/* Loai Container */
	@GetMapping("/api/loaicont")
	public List<DMLoaiCont> getAllLoaiConts() {
		return loaiContService.findAll();
	}

	@GetMapping("/api/loaicont/{id}")
	public ResponseEntity<DMLoaiCont> getLoaiCont(@PathVariable String id) {
		DMLoaiCont loaicont = loaiContService.findByID(id);
		if (loaicont == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(loaicont);
	}

	/* Tau */
	@GetMapping("/api/tau/search")
	public List<DMTau> searchTau(@RequestParam("keyword") String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return tauService.findTop10ByOrderByMaTauAsc();
		} else {
			return tauService.searchByKeyword(keyword.trim());
		}
	}

	/* Cang */
	@GetMapping("/api/cang/search")
	public List<DMCang> searchCang(@RequestParam("keyword") String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return cangService.findTop10ByOrderByMaCangAsc();
		} else {
			return cangService.searchByKeyword(keyword.trim());
		}
	}

}
