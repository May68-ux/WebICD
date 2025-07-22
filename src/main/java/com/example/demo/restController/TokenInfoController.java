package com.example.demo.restController;

import com.example.demo.dto.TokenInfoResponse;
import com.example.demo.security.JwtTokenProvider;
import io.jsonwebtoken.Claims;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/token")
@CrossOrigin
public class TokenInfoController {

	private final JwtTokenProvider tokenProvider;

	public TokenInfoController(JwtTokenProvider tokenProvider) {
		this.tokenProvider = tokenProvider;
	}

	@GetMapping("/info")
	public ResponseEntity<?> getTokenInfo(@RequestHeader("Authorization") String authHeader) {
		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			return ResponseEntity.badRequest().body("Missing or invalid Authorization header.");
		}

		String token = authHeader.substring(7); // Bỏ "Bearer "
		if (!tokenProvider.validateToken(token)) {
			return ResponseEntity.status(401).body("Invalid or expired token.");
		}

		Claims claims = tokenProvider.getAllClaimsFromToken(token);
		List<String> rolesList = claims.get("roles", List.class);
		String roles = rolesList != null ? String.join(",", rolesList) : "";

		return ResponseEntity.ok()
				.body(new TokenInfoResponse(claims.getSubject(), roles, claims.getIssuedAt(), claims.getExpiration()));
	}

}
