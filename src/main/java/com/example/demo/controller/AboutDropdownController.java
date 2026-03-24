package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controller xử lý các trang con trong menu "Giới thiệu".
 */
@Controller
public class AboutDropdownController {

	/**
	 * Trang giới thiệu công ty.
	 *
	 * @param model Model để truyền dữ liệu ra view
	 * @return Tên template HTML
	 */
	@GetMapping("/about/detail-company")
	public String getDetailCompany(Model model) {
		model.addAttribute("currentPage", "about");
		model.addAttribute("pageTitleKey", "menu.about.company");
		return "about-dropdown/Detail-company";
	}

	/**
	 * Trang tầm nhìn - sứ mệnh.
	 *
	 * @param model Model để truyền dữ liệu ra view
	 * @return Tên template HTML
	 */
	@GetMapping("/about/vision")
	public String getVision(Model model) {
		model.addAttribute("currentPage", "about");
		model.addAttribute("pageTitleKey", "menu.about.vision-mission");
		return "about-dropdown/Vision-misson";
	}

	/**
	 * Trang cơ cấu tổ chức.
	 *
	 * @param model Model để truyền dữ liệu ra view
	 * @return Tên template HTML
	 */
	@GetMapping("/about/orgStruct")
	public String getOrganizationalStructure(Model model) {
		model.addAttribute("currentPage", "about");
		model.addAttribute("pageTitleKey", "menu.about.OrgStruct");
		return "about-dropdown/OrgStruct";
	}

	/**
	 * Trang hiển thị ảnh từ thư mục static.
	 *
	 * @param filename Tên file ảnh
	 * @param model    Model để truyền dữ liệu ra view
	 * @return View hiển thị ảnh
	 */
	@GetMapping("/XemHinh")
	public String xemHinh(@RequestParam("filename") String filename, Model model) {
		// Đường dẫn tới file ảnh trong thư mục static
		String imagePath = "/user/assets/img/about/" + filename;

		model.addAttribute("imagePath", imagePath);
		return "view-image"; // tên file html (view-image.html)
	}

	@GetMapping("/about/equipment")
	public String getInfrastructureAndEquipment(Model model) {
		model.addAttribute("currentPage", "about");
		model.addAttribute("pageTitleKey", "menu.about.equipment");
		return "about-dropdown/InfrastructureAndEquipment";
	}

}
