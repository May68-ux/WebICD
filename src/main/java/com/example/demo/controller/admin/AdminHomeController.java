package com.example.demo.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.DMHaBai;
import com.example.demo.model.DMLogin;
import com.example.demo.model.DMRoleAuthorization;
import com.example.demo.model.DMRoles;
import com.example.demo.services.business.inforDropOff.DMHaBaiService;
import com.example.demo.services.business.inforDropOff.DMKhachHangService;
import com.example.demo.services.business.login.DMLoginService;
import com.example.demo.services.business.login.DMRoleAuthorizationService;
import com.example.demo.services.business.login.DMRolesService;

@Controller
public class AdminHomeController {

	private final DMLoginService loginService;
	private final DMRolesService rolesService;
	private final DMKhachHangService khachHangService;
	private final DMRoleAuthorizationService authorService;
	private final DMHaBaiService haBaiService;



	public AdminHomeController(DMLoginService loginService, DMRolesService rolesService,
			DMKhachHangService khachHangService, DMRoleAuthorizationService authorService,
			DMHaBaiService haBaiService) {
		this.loginService = loginService;
		this.rolesService = rolesService;
		this.khachHangService = khachHangService;
		this.authorService = authorService;
		this.haBaiService = haBaiService;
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
		if (account == null)
			return "redirect:/admin/acc";
		model.addAttribute("account", account);
		model.addAttribute("roles", rolesService.findAll());
		model.addAttribute("khachHangs", khachHangService.findAll());
		model.addAttribute("pageName", "accountForm");
		return "admin/index";
	}

	@GetMapping("/admin/author")
	public String listAuthors(Model model) {
		model.addAttribute("authors", authorService.findAll());
		model.addAttribute("pageName", "authorizationList");
		return "admin/index";
	}

	@GetMapping("/admin/author/create")
	public String createAuthorForm(Model model) {
		model.addAttribute("author", new DMRoleAuthorization());
		model.addAttribute("roles", rolesService.findAll());
		model.addAttribute("pageName", "authorizationForm");
		return "admin/index";
	}

	@GetMapping("/admin/author/edit/{id}")
	public String editAuthorForm(@PathVariable String id, Model model) {
		DMRoleAuthorization author = authorService.findByID(id);
		if (author == null)
			return "redirect:/admin/author";
		model.addAttribute("author", author);
		model.addAttribute("roles", rolesService.findAll());
		model.addAttribute("pageName", "authorizationForm");
		return "admin/index";
	}

	@GetMapping("/admin/dropoff")
	public String listHaBai(Model model) {
		model.addAttribute("haBais", haBaiService.findAll());
		model.addAttribute("pageName", "haBaiList");
		return "admin/index";
	}

	@GetMapping("/admin/dropoff/create")
	public String createHaBaiForm(Model model) {
		DMHaBai newHaBai = new DMHaBai(); // hoặc tên class bạn đang dùng
		model.addAttribute("haBai", newHaBai);
		model.addAttribute("pageName", "haBaiForm");
		return "admin/index";
	}

	@GetMapping("/admin/dropoff/edit/{id}")
	public String editHaBaiForm(@PathVariable String id, Model model) {
		DMHaBai haBai = haBaiService.findByID(id);
		if (haBai == null)
			return "redirect:/admin/dropoff";
		model.addAttribute("haBai", haBai);
		model.addAttribute("pageName", "haBaiForm");
		return "admin/index";
	}
	
	@GetMapping("/admin/roles")
	public String listRoles(Model model) {
		model.addAttribute("roles", rolesService.findAll());
		model.addAttribute("pageName", "roleList");
		return "admin/index";
	}

	@GetMapping("/admin/roles/create")
	public String createRoleForm(Model model) {
		model.addAttribute("role", new DMRoles());
		model.addAttribute("pageName", "roleForm");
		return "admin/index";
	}

	@GetMapping("/admin/roles/edit/{id}")
	public String editRoleForm(@PathVariable Integer id, Model model) {
		DMRoles role = rolesService.findByID(id);
		if (role == null) return "redirect:/admin/roles";
		model.addAttribute("role", role);
		model.addAttribute("pageName", "roleForm");
		return "admin/index";
	}


}
