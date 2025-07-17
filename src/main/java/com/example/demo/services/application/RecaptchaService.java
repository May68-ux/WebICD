package com.example.demo.services.application;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


	@Service
	public class RecaptchaService {

		@Value("${recaptcha.secret-key}")
	    private String SECRET_KEY;
		
		@Value("${recaptcha.site-key}")
	    private String SITE_KEY;

	    public boolean verifyCaptcha(String captchaResponse) {

	        try {
	            // URL xác thực reCAPTCHA từ Google
	            String url = "https://www.google.com/recaptcha/api/siteverify";
	            
	            // Tạo đối tượng URL
	            URL obj = new URL(url);
	            HttpURLConnection con = (HttpURLConnection) obj.openConnection();
	            con.setRequestMethod("POST");
	            
	            // Gửi các tham số cần thiết: secret và token nhận được từ frontend
	            String urlParameters = "secret=" + SECRET_KEY + "&response=" + captchaResponse;
	            con.setDoOutput(true);
	            try (OutputStream os = con.getOutputStream()) {
	                byte[] input = urlParameters.getBytes(StandardCharsets.UTF_8);
	                os.write(input, 0, input.length);
	            }

	            // Nhận phản hồi từ Google
	            try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
	                String inputLine;
	                StringBuffer response = new StringBuffer();
	                while ((inputLine = in.readLine()) != null) {
	                    response.append(inputLine);
	                }

	                // Xử lý kết quả phản hồi từ Google (trả về JSON)
	                JSONObject myResponse = new JSONObject(response.toString());
	                return myResponse.getBoolean("success");
	            } catch (JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        return false;
	    }
	    
	    
	    
	}

	
