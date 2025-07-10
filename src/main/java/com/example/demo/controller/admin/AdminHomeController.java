package com.example.demo.controller.admin;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class AdminHomeController {

    @GetMapping("/admin/home")
    public String showAdminHome(Model model) {
    	
        return "admin/index";
    }
    
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // login.html trong thư mục templates
    }
}



