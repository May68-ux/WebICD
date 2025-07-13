//package com.example.demo.controller.admin;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//
//import com.example.demo.model.DMRoleAuthorization;
//import com.example.demo.services.business.login.DMRoleAuthorizationService;
//import com.example.demo.services.business.login.DMRolesService;
//
//@Controller
//@RequestMapping("/admin/author")
//public class AuthorizationsController {
//	
//	private final DMRoleAuthorizationService authorService;
//	
//	private final DMRolesService rolesService;
//
//	public AuthorizationsController(DMRoleAuthorizationService authorService, DMRolesService rolesService) {
//	    this.authorService = authorService;
//	    this.rolesService = rolesService;
//	}
//	
//	@GetMapping
//	public String listAuth(Model model) {
//		model.addAttribute("authors", authorService.findAll());
//		return "admin/authorizations/authorization_list";
//	}
//	
//	
//	@GetMapping("/create")
//	public String showCreateForm(Model model) {
//	    model.addAttribute("author", new DMRoleAuthorization());
//	    model.addAttribute("roles", rolesService.findAll()); 
//	    return "admin/authorizations/authorization_form";
//	}
//
//	@GetMapping("/edit/{id}")
//	public String showEditForm(@PathVariable String id, Model model) {
//	    DMRoleAuthorization author = authorService.findByID(id);
//	    model.addAttribute("author", author);
//	    model.addAttribute("roles", rolesService.findAll()); 
//	    return "admin/authorizations/authorization_form";
//	}
//
//	
//
//	
//	@PostMapping("/save")
//	public String saveAuthor(@ModelAttribute DMRoleAuthorization author) {
//	    if (author.getId() != null && authorService.existsById(author.getId())) {
//	        authorService.update(author);
//	    } else {
//	        authorService.create(author);
//	    }
//	    return "redirect:/admin/author";
//	}
//
//	
//	 @GetMapping("/delete/{id}")
//	    public String deleteAuthor(@PathVariable String id) {
//	        DMRoleAuthorization author = authorService.findByID(id);
//	        authorService.delete(author);
//	        return "redirect:/admin/author";
//	    }
//}
