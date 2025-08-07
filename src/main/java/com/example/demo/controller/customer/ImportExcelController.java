package com.example.demo.controller.customer;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ImportExcelController {
	@GetMapping("/import-page")
	public String showImport() {
		return "customer/import/import";
	}
	
}
