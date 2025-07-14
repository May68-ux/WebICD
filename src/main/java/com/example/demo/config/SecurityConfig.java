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

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	private final CustomUserDetailsService customUserDetailsService;

	public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
		this.customUserDetailsService = customUserDetailsService;
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.cors(cors -> cors.disable()).csrf(csrf -> csrf.disable());

		http.authorizeHttpRequests(
				auth -> auth
				.requestMatchers("/admin/**").hasRole("ADMIN")
				.requestMatchers("/customer/**").authenticated()
				
				.anyRequest().permitAll());

		http.formLogin((form -> form
				.loginPage("/login")
				.defaultSuccessUrl("/customer/habaict", true)));
//		http.formLogin(
//				login -> login.loginPage("/login")
//				.permitAll()
//				.successHandler((request, response, authentication) -> {
//
//					authentication.getAuthorities().forEach(auth -> {
//						try {
//
//						} catch (Exception e) {
//							// TODO: handle exception
//						}
//					});
//				}));

		http.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/login?logout").permitAll());

		http.userDetailsService(customUserDetailsService);

		return http.build();
	}

	@Bean
	public SecurityContextRepository securityContextRepository() {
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

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(10);
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	    return config.getAuthenticationManager();
	}
}
