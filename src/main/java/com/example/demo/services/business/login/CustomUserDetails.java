package com.example.demo.services.business.login;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import com.example.demo.model.DMLogin;

public class CustomUserDetails extends User {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final DMLogin user;

	public CustomUserDetails(DMLogin user) {
		super(user.getId(), user.getPass(),
				List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().getRoleName())));
		this.user = user;
	}

	public DMLogin getUser() {
		return user;
	}

	@Override
	public String getPassword() {
		return user.getPass();
	}

	@Override
	public String getUsername() {
		return user.getId();
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}
}
