package com.example.demo.restController;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.DMRoleAuthorization;
import com.example.demo.services.business.login.DMRoleAuthorizationService;

@RestController
@RequestMapping("/api/admin/author")
public class AuthorizationRestController {

	private final DMRoleAuthorizationService authorService;

	public AuthorizationRestController(DMRoleAuthorizationService authorService) {
		this.authorService = authorService;
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public List<DMRoleAuthorization> listAuthors() {
		return authorService.findAll();
	}

	@PreAuthorize("hasRole('ADMIN') or hasAuthority(#id)")
	@GetMapping("/{id}")
	public ResponseEntity<DMRoleAuthorization> getAuthor(@PathVariable String id) {
		DMRoleAuthorization author = authorService.findByID(id);
		if (author == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(author);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<?> createAuthor(@RequestBody DMRoleAuthorization author) {
		if (author.getId() != null && authorService.existsById(author.getId())) {
			authorService.update(author);
		} else {
			authorService.create(author);
		}
		return ResponseEntity.ok(author);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<?> updateAuthor(@PathVariable String id, @RequestBody DMRoleAuthorization authorDetails) {
		DMRoleAuthorization author = authorService.findByID(id);
		if (author == null) {
			return ResponseEntity.notFound().build();
		}
		// Update các trường nếu cần
		author.setRole(authorDetails.getRole());
		authorService.update(author);
		return ResponseEntity.ok(author);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteAuthor(@PathVariable String id) {
		DMRoleAuthorization author = authorService.findByID(id);
		if (author == null) {
			return ResponseEntity.notFound().build();
		}
		authorService.delete(author);
		return ResponseEntity.noContent().build();
	}
}
