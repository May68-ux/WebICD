package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TokenInfoResponse {
	public String username;
	public String roles;
	public Object issuedAt;
	public Object expiration;
}
