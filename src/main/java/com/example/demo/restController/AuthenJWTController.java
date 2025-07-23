package com.example.demo.restController;

import com.example.demo.dto.JwtResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.security.JwtTokenProvider;
import com.example.demo.services.business.login.CustomUserDetails;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthenJWTController {

	private final AuthenticationManager authenticationManager;
	private final JwtTokenProvider tokenProvider;

	public AuthenJWTController(AuthenticationManager authenticationManager, JwtTokenProvider tokenProvider) {
		this.authenticationManager = authenticationManager;
		this.tokenProvider = tokenProvider;
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
		try {
			// Xác thực username + password
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

			// Lấy thông tin người dùng từ principal
			CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

			// Tạo JWT
			String token = tokenProvider.generateToken(authentication);

			// Trả về token + role
			JwtResponse response = new JwtResponse(token, userDetails.getUser().getId(),
					userDetails.getUser().getRole().getRoleName());

			return ResponseEntity.ok(response);

		} catch (LockedException e) {
			System.out.println("🚫 Tài khoản bị khóa: " + e.getMessage());
			return ResponseEntity.status(403).body("🚫 Tài khoản đã bị khóa.");
		} catch (BadCredentialsException e) {
			System.out.println("❌ Sai tài khoản hoặc mật khẩu.");
			return ResponseEntity.status(401).body("❌ Sai tài khoản hoặc mật khẩu.");
		} catch (AuthenticationException e) {
			System.out.println("🚫 Lỗi xác thực: " + e.getMessage());
			return ResponseEntity.status(401).body("❌ Lỗi xác thực.");
		}

	}
}
