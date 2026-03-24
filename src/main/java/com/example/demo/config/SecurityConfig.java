package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;

//import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import com.example.demo.security.CustomAccessDeniedHandler;
import com.example.demo.security.CustomAuthenticationProvider;
import com.example.demo.security.JwtAuthenticationFilter;
import com.example.demo.security.JwtTokenProvider;
import com.example.demo.services.business.login.CustomUserDetailsService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Cấu hình bảo mật (Spring Security) cho toàn bộ ứng dụng.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	private final CustomUserDetailsService customUserDetailsService;
	private final CustomAuthenticationSuccessHandler successHandler;
	private final JwtTokenProvider tokenProvider;

	@Autowired
	private CustomAccessDeniedHandler accessDeniedHandler;

	@Autowired
	private CustomAuthenticationFailureHandler denyFailureHandler;

	public SecurityConfig(CustomUserDetailsService customUserDetailsService,
			CustomAuthenticationSuccessHandler successHandler, JwtTokenProvider tokenProvider,
			CustomAccessDeniedHandler accessDeniedHandler) {
		this.customUserDetailsService = customUserDetailsService;
		this.successHandler = successHandler;
		this.tokenProvider = tokenProvider;
		this.accessDeniedHandler = accessDeniedHandler;
	}

	/**
	 * Cấu hình luồng bảo mật chính của ứng dụng.
	 *
	 * @param http HttpSecurity
	 * @return SecurityFilterChain
	 * @throws Exception nếu cấu hình sai
	 */
	@Bean
	@Order(0)
	SecurityFilterChain importApiSecurityFilterChain(HttpSecurity http) throws Exception {
		http
				.securityMatcher("/api/import/**") // chỉ áp dụng cho import
				.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
				.sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
				.formLogin(form -> form
						.loginPage("/login")
						.successHandler(successHandler)
						.failureHandler(denyFailureHandler)
						.permitAll())
				.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/login?logout"))
				.exceptionHandling(exception -> exception
						.authenticationEntryPoint((request, response, authException) -> {
							response.setContentType("application/json;charset=UTF-8");
							response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
							response.getWriter().write("{\"error\": \"Unauthorized\", \"message\": \""
									+ authException.getMessage() + "\"}");
						})
						.accessDeniedHandler(accessDeniedHandler));

		return http.build();
	}

	@Bean
	@Order(1)
	SecurityFilterChain apiSecurityFilterChain(HttpSecurity http) throws Exception {
		JwtAuthenticationFilter jwtFilter = new JwtAuthenticationFilter(tokenProvider, customUserDetailsService);
		http.securityMatcher("/api/**").cors(cors -> cors.disable()).csrf(csrf -> csrf.disable())
				.sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(
						auth -> auth.requestMatchers(
								"/api/auth/login",
								"/api/tau/search",
								"/api/cang/search",
								"/api/import/**",
								"/api/loaicont",
								"/api/loaicont/**",
								"/api/hangtau",
								"/api/hangtau/**",
								"/api/habai",
								"/api/habai/**").permitAll()
								.anyRequest().authenticated())
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class).exceptionHandling(
						exception -> exception.authenticationEntryPoint((request, response, authException) -> {
							response.setContentType("application/json;charset=UTF-8");
							response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
							response.getWriter().write("{\"error\": \"Unauthorized\", \"message\": \""
									+ authException.getMessage() + "\"}");
						}).accessDeniedHandler(accessDeniedHandler));
		return http.build();
	}

	@Bean
	@Order(2)
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		JwtAuthenticationFilter jwtFilter = new JwtAuthenticationFilter(tokenProvider, customUserDetailsService);
		http.cors(cors -> cors.disable()).csrf(csrf -> csrf.disable());

		http.authorizeHttpRequests(auth -> auth
				// ── Static assets ────────────────────────────────────────────
				.requestMatchers(
						"/css/**",
						"/js/**",
						"/images/**",
						"/webjars/**",
						"/favicon.ico",
						"/admin/assets/**",
						"/user/assets/**",
						"/admin/api/**",
						"/admin/api/login.html",
						"/user/api/**")
				.permitAll()
				// ── Public frontend pages ────────────────────────────────────
				.requestMatchers(
						"/",
						"/index",
						"/Home",
						"/news/**",
						"/recruitment",
						"/contact",
						"/service",
						"/legal-documents",
						"/download/**",
						"/view-image/**",
						"/login",
						"/chat")
				.permitAll()
				// ── Public API endpoints (search widgets, no auth needed) ────
				.requestMatchers(
						"/api/cang/search",
						"/api/tau/search")
				.permitAll()
				// ── Role-restricted admin pages ──────────────────────────────
				.requestMatchers("/admin/recruitment/**", "/admin/news/**", "/admin/home")
				.hasAnyRole("ADMIN", "ADMIN_LIMITED")
				.requestMatchers("/admin/**").hasRole("ADMIN")
				// ── Authenticated customer / import area ─────────────────────
				.requestMatchers(
						"/customer/**",
						"/import-page",
						"/api/import/**")
				.authenticated()
				// ── DEFAULT DENY: every other endpoint requires login ─────────
				.anyRequest().authenticated())
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

		http.formLogin(form -> form
				.loginPage("/login")
				.successHandler(successHandler)
				.failureHandler(denyFailureHandler).permitAll());

		http.logout(logout -> logout
				.logoutUrl("/logout")
				.logoutSuccessUrl("/login?logout").permitAll());

		// Thêm để trả JSON lỗi khi gọi API chưa login, thay vì redirect form login
		http.exceptionHandling(exception -> exception.authenticationEntryPoint((request, response, authException) -> {
			String path = request.getRequestURI();
			// Chỉ trả JSON lỗi cho các đường dẫn API, ví dụ các đường dẫn bắt đầu bằng
			// /admin hoặc /customer
			if (path.startsWith("/admin") || path.startsWith("/customer")) {
				response.setContentType("application/json;charset=UTF-8");
				response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
				response.getWriter()
						.write("{\"error\": \"Unauthorized\", \"message\": \"" + authException.getMessage() + "\"}");
			} else {
				// Đường dẫn khác thì redirect login như cũ
				response.sendRedirect("/login");
			}
		}).accessDeniedHandler(accessDeniedHandler));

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
