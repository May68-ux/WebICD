package com.example.demo.controller.admin;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.DMLogin;
import com.example.demo.services.business.inforDropOff.DMKhachHangService;
import com.example.demo.services.business.login.DMLoginService;
import com.example.demo.services.business.login.DMRolesService;


@Controller
public class AdminHomeController {
	
	private final DMLoginService loginService;
	private final DMRolesService rolesService;
	private final DMKhachHangService khachHangService;
	

    

	public AdminHomeController(DMLoginService loginService, DMRolesService rolesService,
			DMKhachHangService khachHangService) {
		this.loginService = loginService;
		this.rolesService = rolesService;
		this.khachHangService = khachHangService;
	}

	@GetMapping("/admin/home")
    public String showAdminHome(Model model) {
    	
        return "admin/index";
    }
    
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // login.html trong thư mục templates
    }
    
    @GetMapping("/admin/acc")
    public String listAcc(Model model) {
        model.addAttribute("accs", loginService.findAll());
        model.addAttribute("pageName", "accountList");
        return "admin/index";
    }

    @GetMapping("/admin/acc/create")
    public String createForm(Model model) {
        model.addAttribute("account", new DMLogin());
        model.addAttribute("roles", rolesService.findAll());
        model.addAttribute("khachHangs", khachHangService.findAll());
        model.addAttribute("pageName", "accountForm");
        return "admin/index";
    }

    @GetMapping("/admin/acc/edit/{id}")
    public String editForm(@PathVariable String id, Model model) {
        DMLogin account = loginService.findByID(id);
        if (account == null) return "redirect:/admin/acc";
        model.addAttribute("account", account);
        model.addAttribute("roles", rolesService.findAll());
        model.addAttribute("khachHangs", khachHangService.findAll());
        model.addAttribute("pageName", "accountForm");
        return "admin/index";
    }


}



