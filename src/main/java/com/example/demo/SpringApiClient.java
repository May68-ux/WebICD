package com.example.demo;

import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

public class SpringApiClient {

	private static final String BASE_URL = "http://192.168.50.18:8080/api";

	public static void main(String[] args) {
		RestTemplate restTemplate = new RestTemplate();

		// 1. Đăng nhập để lấy token
		String loginUrl = BASE_URL + "/auth/login";
		Map<String, String> loginRequest = new HashMap<>();
		loginRequest.put("username", "admin123");
		loginRequest.put("password", "123456");

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

		HttpEntity<Map<String, String>> request = new HttpEntity<>(loginRequest, headers);

		ResponseEntity<Map> response = restTemplate.postForEntity(loginUrl, request, Map.class);
		String token = (String) response.getBody().get("token");

		// 2. Gọi API được bảo vệ
		String protectedUrl = BASE_URL + "/loaicont";
		HttpHeaders authHeaders = new HttpHeaders();
		authHeaders.setBearerAuth(token);

		HttpEntity<Void> entity = new HttpEntity<>(authHeaders);
		ResponseEntity<String> protectedResponse = restTemplate.exchange(protectedUrl, HttpMethod.GET, entity,
				String.class);
		System.out.println("Token: " + token);
		System.out.println("Token sẽ hết hạn sau 15p, sau khi hết hạn hãy gọi lại api login để lấy token mới ");
		System.out.println("Response:\n" + protectedResponse.getBody());
	}
}
