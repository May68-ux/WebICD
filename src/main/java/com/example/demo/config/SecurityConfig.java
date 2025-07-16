package com.example.demo.config;

//import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import com.example.demo.services.business.login.CustomUserDetailsService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Cấu hình bảo mật (Spring Security) cho toàn bộ ứng dụng.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	private final CustomUserDetailsService customUserDetailsService;
	private final CustomAuthenticationSuccessHandler successHandler;

	public SecurityConfig(CustomUserDetailsService customUserDetailsService,
			CustomAuthenticationSuccessHandler successHandler) {
		this.customUserDetailsService = customUserDetailsService;
		this.successHandler = successHandler;
	}

	/**
	 * Cấu hình luồng bảo mật chính của ứng dụng.
	 *
	 * @param http HttpSecurity
	 * @return SecurityFilterChain
	 * @throws Exception nếu cấu hình sai
	 */
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.cors(cors -> cors.disable()).csrf(csrf -> csrf.disable());

		http.authorizeHttpRequests(auth -> auth
				.requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**", "/favicon.ico", "/admin/assets/**",
						"/user/assets/**")
				.permitAll().requestMatchers("/admin/recruitment/**", "/admin/news/**", "/admin/home")
				.hasAnyRole("ADMIN", "ADMIN_LIMITED").requestMatchers("/admin/**").hasRole("ADMIN")
				.requestMatchers("/customer/**").authenticated()

				.anyRequest().permitAll());

		http.formLogin(form -> form.loginPage("/login").successHandler(successHandler).permitAll());

		http.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/login?logout").permitAll());

		http.userDetailsService(customUserDetailsService);

		return http.build();
	}

	/**
	 * Bean cho SecurityContext lưu vào session, với logic clear context nếu null.
	 *
	 * @return SecurityContextRepository
	 */
	@Bean
	SecurityContextRepository securityContextRepository() {
		return new HttpSessionSecurityContextRepository() {
			@Override
			public void saveContext(SecurityContext context, HttpServletRequest request, HttpServletResponse response) {
				if (context == null) {
					SecurityContextHolder.clearContext();
				}
				super.saveContext(context, request, response);
			}
		};
	}

	/**
	 * Mã hóa mật khẩu bằng BCrypt với strength = 10.
	 *
	 * @return PasswordEncoder
	 */
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(10);
	}

	/**
	 * Lấy AuthenticationManager từ cấu hình Spring.
	 *
	 * @param config AuthenticationConfiguration
	 * @return AuthenticationManager
	 * @throws Exception nếu lỗi cấu hình
	 */
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}
}
