//package com.example.demo.controller.admin;
//
//import java.util.List;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//import com.example.demo.model.DMLogin;
//import com.example.demo.model.DMRoles;
//import com.example.demo.services.business.inforDropOff.DMKhachHangService;
//import com.example.demo.services.business.login.DMLoginService;
//import com.example.demo.services.business.login.DMRolesService;
//
//@Controller
//@RequestMapping("/admin/acc")
//public class AccountController {
//
//	private final DMLoginService loginService;
//	private final DMRolesService rolesService;
//	private final DMKhachHangService khachHangService;
//
//	public AccountController(DMLoginService loginService, DMRolesService rolesService,
//			DMKhachHangService khachHangService) {
//		this.loginService = loginService;
//		this.rolesService = rolesService;
//		this.khachHangService = khachHangService;
//	}
//
//    @GetMapping
//    public String listAcc(Model model) {
//        model.addAttribute("accs", loginService.findAll());
//        return "admin/account/account_list";
//    }
//
//    @GetMapping("/create")
//    public String showCreateForm(Model model) {
//        model.addAttribute("account", new DMLogin());
//        List<DMRoles> roles = rolesService.findAll();
//        model.addAttribute("roles", roles);
//        model.addAttribute("khachHangs", khachHangService.findAll());
//        return "admin/account/account_form";
//    }
//
//    @GetMapping("/edit/{id}")
//    public String showEditForm(@PathVariable String id, Model model) {
//        DMLogin account = loginService.findByID(id);
//        if (account == null) {
//            // Bạn có thể xử lý redirect hoặc báo lỗi phù hợp
//            return "redirect:/admin/acc";
//        }
//        model.addAttribute("account", account);
//        List<DMRoles> roles = rolesService.findAll();
//        model.addAttribute("roles", roles);
//        model.addAttribute("khachHangs", khachHangService.findAll());
//        return "admin/account/account_form";
//    }
//    
//    
//    
//
//    @PostMapping("/save")
//    public String saveAccount(@ModelAttribute DMLogin account) {
//        if (account.getId() == null || !loginService.existsById(account.getId())) {
//            loginService.create(account);
//        } else {
//            loginService.update(account);
//        }
//        return "redirect:/admin/acc";
//    }
//
//    @GetMapping("/delete/{id}")
//    public String deleteAccount(@PathVariable String id) {
//        DMLogin account = loginService.findByID(id);
//        if (account != null) {
//            loginService.delete(account);
//        }
//        return "redirect:/admin/acc";
//    }
//}
