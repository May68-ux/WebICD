package com.example.demo.security;

import com.example.demo.config.JwtProperties;
import com.example.demo.services.business.login.CustomUserDetails;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.security.core.authority.SimpleGrantedAuthority;


import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JwtTokenProvider {

	private final JwtProperties jwtProperties;
	private SecretKey secretKey;

	public JwtTokenProvider(JwtProperties jwtProperties) {
		this.jwtProperties = jwtProperties;
	}

	@PostConstruct
	public void init() {
		byte[] decodedKey = Base64.getDecoder().decode(jwtProperties.getSecret());
		this.secretKey = Keys.hmacShaKeyFor(decodedKey);
	}

	public String generateToken(Authentication authentication) {
		CustomUserDetails userPrincipal = (CustomUserDetails) authentication.getPrincipal();

		 // Lấy danh sách roles và permissions dưới dạng List<String>
	    List<String> authorities = userPrincipal.getAuthorities()
	        .stream()
	        .map(GrantedAuthority::getAuthority)
	        .collect(Collectors.toList());

		Date now = new Date();
		Date expiryDate = new Date(now.getTime() + jwtProperties.getExpiration());

		return Jwts.builder()
				.setSubject(userPrincipal.getUsername())
				.claim("roles", authorities)
				.setIssuedAt(now)
				.setExpiration(expiryDate)
				.signWith(secretKey, SignatureAlgorithm.HS512)
				.compact();
	}

	public String getUsernameFromJWT(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(secretKey)
				.build().parseClaimsJws(token)
				.getBody()
				.getSubject();
	}

	public boolean validateToken(String token) {
		try {
			Jwts.parserBuilder()
			.setSigningKey(secretKey)
			.build().parseClaimsJws(token);
			return true;
		} catch (JwtException | IllegalArgumentException e) {
			System.out.println("Invalid JWT: " + e.getMessage());
			return false;
		}
	}

	public Claims getAllClaimsFromToken(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(secretKey)
				.build().parseClaimsJws(token)
				.getBody();
	}

	public List<SimpleGrantedAuthority> getAuthoritiesFromJWT(String token) {
	    Claims claims = getAllClaimsFromToken(token);

	    List<String> roles = claims.get("roles", List.class);
	    if (roles == null) {
	        return List.of();
	    }

	    return roles.stream()
	            .map(SimpleGrantedAuthority::new)
	            .collect(Collectors.toList());
	}
}
