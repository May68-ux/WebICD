package com.example.demo.restController;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.DMHaBaiDTO;
import com.example.demo.services.dto.DMHaBaiDTOService;

@RestController
@RequestMapping("/api/habai")
public class DMHaBaiDTORestController {

	private final DMHaBaiDTOService dtoService;

	public DMHaBaiDTORestController(DMHaBaiDTOService dtoService) {
		this.dtoService = dtoService;
	}

	@GetMapping
	public ResponseEntity<List<DMHaBaiDTO>> getAll() {
		List<DMHaBaiDTO> list = dtoService.findAll();
		return ResponseEntity.ok(list);
	}

	@GetMapping("/{id}")
	public ResponseEntity<DMHaBaiDTO> getById(@PathVariable String id) {
		DMHaBaiDTO dto = dtoService.findByID(id);
		return ResponseEntity.ok(dto);
	}

	@PostMapping
	public ResponseEntity<DMHaBaiDTO> create(@RequestBody DMHaBaiDTO dto) {
		DMHaBaiDTO created = dtoService.saveOrUpdate(dto);
		return ResponseEntity.ok(created);
	}

	@PutMapping("/{id}")
	public ResponseEntity<DMHaBaiDTO> update(@PathVariable String id, @RequestBody DMHaBaiDTO dto) {
		dto.setId(id);
		DMHaBaiDTO updated = dtoService.saveOrUpdate(dto);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable String id) {
		dtoService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
