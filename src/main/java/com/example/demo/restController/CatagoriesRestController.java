package com.example.demo.restController;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.services.business.dropOffRegistration.DMCangService;
import com.example.demo.services.business.dropOffRegistration.DMTauService;
import com.example.demo.model.DMCang;
import com.example.demo.model.DMTau;

@RestController
public class CatagoriesRestController {
	private DMTauService tauService;
	private DMCangService cangService;

	public CatagoriesRestController(DMTauService tauService, DMCangService cangService) {
		super();
		this.tauService = tauService;
		this.cangService = cangService;
	}

	@GetMapping("/api/tau/search")
	public List<DMTau> searchTau(@RequestParam("keyword") String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return tauService.findAll();
		} else {
			return tauService.searchByKeyword(keyword.trim());
		}
	}

	@GetMapping("/api/cang/search")
	public List<DMCang> searchCang(@RequestParam("keyword") String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return cangService.findAll();
		} else {
			return cangService.searchByKeyword(keyword.trim());
		}
	}

}
