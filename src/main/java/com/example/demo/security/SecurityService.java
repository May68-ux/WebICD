package com.example.demo.security;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.example.demo.dto.DMHaBaiDTO;
import com.example.demo.services.business.login.CustomUserDetails;
import com.example.demo.services.dto.DMHaBaiDTOService;

@Component("securityService")
public class SecurityService {

	private final DMHaBaiDTOService dtoService;

	public SecurityService(DMHaBaiDTOService dtoService) {
		this.dtoService = dtoService;
	}

	public boolean hasAccessToHaBai(String haBaiId, Authentication authentication) {
		DMHaBaiDTO dto = dtoService.findByID(haBaiId);
		if (dto == null)
			return false;

		Object principal = authentication.getPrincipal();
		if (!(principal instanceof CustomUserDetails))
			return false;

		String currentMaKH = ((CustomUserDetails) principal).getMaKH();
		return dto.getMaKH().equals(currentMaKH);
	}

}
