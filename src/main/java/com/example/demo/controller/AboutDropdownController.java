package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AboutDropdownController {
	
	@RequestMapping("/about/detail-company")
	public String getDetailCompany(Model model) {
	    model.addAttribute("currentPage", "about");
	    model.addAttribute("pageTitleKey", "menu.about.company");
	    return "about-dropdown/Detail-company";
	}
	
	@RequestMapping("/about/vision")
	public String getVision(Model model) {
	    model.addAttribute("currentPage", "about");
	    model.addAttribute("pageTitleKey", "menu.about.vision-mission");
	    return "about-dropdown/Vision-misson";
	}
	
	@RequestMapping("/about/orgStruct")
	public String getOrganizationalStructure(Model model) {
	    model.addAttribute("currentPage", "about");
	    model.addAttribute("pageTitleKey", "menu.about.OrgStruct");
	    return "about-dropdown/OrgStruct";
	}
	
	@GetMapping("/XemHinh")
	public String xemHinh(@RequestParam("filename") String filename, Model model) {
	    // Đường dẫn tới file ảnh trong thư mục static
	    String imagePath = "/assets/img/about/" + filename;

	    model.addAttribute("imagePath", imagePath);
	    return "view-image";  // tên file html (view-image.html)
	}
	
	@RequestMapping("/about/equipment")
	public String getInfrastructureAndEquipment(Model model) {
	    model.addAttribute("currentPage", "about");
	    model.addAttribute("pageTitleKey", "menu.about.equipment");
	    return "about-dropdown/InfrastructureAndEquipment";
	}


}
