//package com.example.demo.controller.admin;
//
//
//import com.example.demo.model.DMRoles;
//import com.example.demo.services.business.login.DMRolesService;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/admin/roles")
//public class RolesController {
//
//    private final DMRolesService rolesService;
//
//    public RolesController(DMRolesService rolesService) {
//        this.rolesService = rolesService;
//    }
//
//    @GetMapping
//    public String listRoles(Model model) {
//        model.addAttribute("roles", rolesService.findAll());
//        return "admin/roles/role_list"; // Bạn cần tạo thêm file role_list.html
//    }
//
//    @GetMapping("/create")
//    public String showCreateForm(Model model) {
//        model.addAttribute("role", new DMRoles());
//        return "admin/roles/role_form";
//    }
//
//    @GetMapping("/edit/{id}")
//    public String showEditForm(@PathVariable Integer id, Model model) {
//        DMRoles role = rolesService.findByID(id);
//        model.addAttribute("role", role);
//        return "admin/roles/role_form";
//    }
//
//    @PostMapping("/save")
//    public String saveRole(@ModelAttribute DMRoles role) {
//        if (role.getId() == null || !rolesService.existsById(role.getId())) {
//            rolesService.create(role);
//        } else {
//            rolesService.update(role);
//        }
//        return "redirect:/admin/roles";
//    }
//
//    @GetMapping("/delete/{id}")
//    public String deleteRole(@PathVariable Integer id) {
//        DMRoles role = rolesService.findByID(id);
//        rolesService.delete(role);
//        return "redirect:/admin/roles";
//    }
//}
//
