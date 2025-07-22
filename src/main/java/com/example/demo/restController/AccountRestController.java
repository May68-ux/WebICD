package com.example.demo.restController;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.DMLogin;
import com.example.demo.services.business.login.DMLoginService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin/acc")
public class AccountRestController {

	private final DMLoginService loginService;

	public AccountRestController(DMLoginService loginService) {
		this.loginService = loginService;
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public List<DMLogin> listAccounts() {
		return loginService.findAll();
	}

	@PreAuthorize("hasRole('ADMIN') or #id == authentication.name")
	@GetMapping("/{id}")
	public ResponseEntity<DMLogin> getAccount(@PathVariable String id) {
		DMLogin account = loginService.findByID(id);
		if (account == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(account);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<?> createAccount(@Valid @RequestBody DMLogin account, BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
		}
		DMLogin saved = loginService.save(account);
		return ResponseEntity.ok(saved);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<?> updateAccount(@PathVariable String id, @Valid @RequestBody DMLogin accountDetails,
			BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
		}
		DMLogin account = loginService.findByID(id);
		if (account == null) {
			return ResponseEntity.notFound().build();
		}
		account.setId(accountDetails.getId());
		account.setPass(accountDetails.getPass());
		account.setRole(accountDetails.getRole());
		account.setKhachHang(accountDetails.getKhachHang());
		DMLogin updated = loginService.save(account);
		return ResponseEntity.ok(updated);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteAccount(@PathVariable String id) {
		DMLogin account = loginService.findByID(id);
		if (account == null) {
			return ResponseEntity.notFound().build();
		}
		loginService.delete(account);
		return ResponseEntity.noContent().build();
	}
}
