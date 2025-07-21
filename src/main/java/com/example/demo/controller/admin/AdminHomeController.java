package com.example.demo.controller.admin;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.NewsArticle;
import com.example.demo.dto.RecruitmentInfo;
import com.example.demo.model.DMHaBai;
import com.example.demo.model.DMLogin;
import com.example.demo.model.DMRoleAuthorization;
import com.example.demo.model.DMRoles;
import com.example.demo.services.application.NewsService;
import com.example.demo.services.application.RecruitmentService;
import com.example.demo.services.business.inforDropOff.DMHaBaiService;
import com.example.demo.services.business.inforDropOff.DMKhachHangService;
import com.example.demo.services.business.login.DMLoginService;
import com.example.demo.services.business.login.DMRoleAuthorizationService;
import com.example.demo.services.business.login.DMRolesService;

import jakarta.validation.Valid;

@Controller
public class AdminHomeController {

	private final DMLoginService loginService;
	private final DMRolesService rolesService;
	private final DMKhachHangService khachHangService;
	private final DMRoleAuthorizationService authorService;
	private final DMHaBaiService haBaiService;
	private final RecruitmentService recruitmentService;
	private final NewsService newsService;

	public AdminHomeController(DMLoginService loginService, DMRolesService rolesService,
			DMKhachHangService khachHangService, DMRoleAuthorizationService authorService, DMHaBaiService haBaiService,
			RecruitmentService recruitmentService, NewsService newsService) {
		this.loginService = loginService;
		this.rolesService = rolesService;
		this.khachHangService = khachHangService;
		this.authorService = authorService;
		this.haBaiService = haBaiService;
		this.recruitmentService = recruitmentService;
		this.newsService = newsService;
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
	
	@PostMapping("/admin/acc/save")
	public String saveAccount(@Valid @ModelAttribute("account") DMLogin account,
	                          BindingResult bindingResult,
	                          Model model) {

	    if (bindingResult.hasErrors()) {
	        model.addAttribute("roles", rolesService.findAll());
	        model.addAttribute("khachHangs", khachHangService.findAll());
	        return "/admin/acc"; // Tên view form của bạn
	    }

	    // Xử lý save hoặc update
	    loginService.save(account);

	    return "redirect:/admin/acc";
	}
	
	@GetMapping("/admin/acc/delete/{id}")
	public String deleteAccount(@PathVariable String id) {
		DMLogin account = loginService.findByID(id);
		if (account != null) {
			loginService.delete(account);
		}
		return "redirect:/admin/acc";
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

	@PostMapping("/admin/author/save")
	public String saveAuthor(@ModelAttribute DMRoleAuthorization author) {
		if (author.getId() != null && authorService.existsById(author.getId())) {
			authorService.update(author);
		} else {
			authorService.create(author);
		}
		return "redirect:/admin/author";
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

	@GetMapping("/admin/author/delete/{id}")
	public String deleteAuthor(@PathVariable String id) {
		DMRoleAuthorization author = authorService.findByID(id);
		if (author != null) {
			authorService.delete(author);
		}
		return "redirect:/admin/author";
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
		if (role == null)
			return "redirect:/admin/roles";
		model.addAttribute("role", role);
		model.addAttribute("pageName", "roleForm");
		return "admin/index";
	}

	@PostMapping("/admin/roles/save")
	public String saveRole(@ModelAttribute DMRoles role,
			@RequestParam(value = "permissionIds", required = false) List<String> permissionIds) {

		List<DMRoleAuthorization> selectedPermissions = new ArrayList<>();

		if (permissionIds != null && !permissionIds.isEmpty()) {
			for (String permId : permissionIds) {
				DMRoleAuthorization perm = authorService.findByID(permId);
				if (perm != null) {
					perm.setRole(role);
					selectedPermissions.add(perm);
				}
			}
		}

		role.setPermissions(selectedPermissions);

		if (role.getId() != null && rolesService.existsById(role.getId())) {
			rolesService.update(role); // dùng update nếu đã tồn tại
		} else {
			rolesService.create(role); // dùng create nếu là mới
		}

		return "redirect:/admin/roles";
	}

	@GetMapping("/admin/roles/delete/{id}")
	public String deleteRole(@PathVariable Integer id) {
		DMRoles role = rolesService.findByID(id);
		if (role != null) {
			rolesService.delete(role); // delete entity
		}
		return "redirect:/admin/roles";
	}

	// --- News ---
	@GetMapping("/admin/news")
	public String newsList(Model model) {
		model.addAttribute("pageName", "newsList");
		model.addAttribute("newsList", newsService.getAllNews());
		model.addAttribute("newsArticle", new NewsArticle()); // trống để thêm mới
		return "admin/index";
	}

	@GetMapping("/admin/news/edit/{id}")
	public String newsEdit(@PathVariable int id, Model model) {
		NewsArticle newsArticle;
		if (id == 0) {
			newsArticle = new NewsArticle();
		} else {
			newsArticle = newsService.getNewsById((long) id);
			if (newsArticle == null)
				return "redirect:/admin/news";
		}
		model.addAttribute("pageName", "newsForm");
		model.addAttribute("newsArticle", newsArticle);
		return "admin/index";
	}

//	@PostMapping("/admin/news/save")
//	public String newsSave(@ModelAttribute NewsArticle newsArticle) {
//		newsService.saveNewsArticle(newsArticle);
//		return "redirect:/admin/news";
//	}

	@PostMapping("/admin/news/save")
	public String newsSave(@Valid @ModelAttribute("newsArticle") NewsArticle newsArticle, BindingResult bindingResult,
			Model model) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("pageName", "newsForm");
			model.addAttribute("newsArticle", newsArticle);
			return "admin/index"; // trả về trang form để hiển thị lỗi
		}

		newsService.saveNewsArticle(newsArticle);
		return "redirect:/admin/news";
	}

	@GetMapping("/admin/news/delete/{id}")
	public String deleteNews(@PathVariable Long id) {
		newsService.deleteNewsById(id);
		return "redirect:/admin/news";
	}

	// --- Recruitment ---

	@GetMapping("/admin/recruitment")
	public String recruitmentList(Model model) {
		model.addAttribute("pageName", "recruitmentList");
		model.addAttribute("recruitments", recruitmentService.getRecruitments());
		model.addAttribute("recruitment", new RecruitmentInfo()); // để form tạo mới có dữ liệu rỗng
		return "admin/index";
	}

	@GetMapping("/admin/recruitment/edit/{id}")
	public String recruitmentEdit(@PathVariable int id, Model model) {
		RecruitmentInfo recruitment;
		if (id == 0) {
			recruitment = new RecruitmentInfo();
		} else {
			recruitment = recruitmentService.getRecruitmentById(id);
			if (recruitment == null) {
				return "redirect:/admin/recruitment";
			}
		}
		model.addAttribute("pageName", "recruitmentForm");
		model.addAttribute("recruitment", recruitment);
		return "admin/index";
	}

//	@PostMapping("/admin/recruitment/save")
//	public String recruitmentSave(@ModelAttribute RecruitmentInfo recruitmentInfo) {
//		recruitmentService.saveOrUpdateRecruitment(recruitmentInfo);
//		return "redirect:/admin/recruitment";
//	}

	@PostMapping("/admin/recruitment/save")
	public String recruitmentSave(@Valid @ModelAttribute("recruitment") RecruitmentInfo recruitmentInfo,
			BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("pageName", "recruitmentForm");
			return "admin/index";
		}
		recruitmentService.saveOrUpdateRecruitment(recruitmentInfo);
		return "redirect:/admin/recruitment";
	}

	@GetMapping("/admin/recruitment/delete/{id}")
	public String deleteRecruitment(@PathVariable Integer id) {
		recruitmentService.deleteRecruitmentById(id);
		return "redirect:/admin/recruitment";
	}

}
