package com.example.demo.config;

//import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.cors(cors -> cors.disable()).csrf(csrf -> csrf.disable());

		http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated());
		
		
		http.formLogin(
				(form -> form
		                .defaultSuccessUrl("/Home", true))
				);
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

		return http.build();
	}

//	@Bean
//	public UserDetailsService userDetailsService(DataSource dataSource) {
//		JdbcUserDetailsManager manager = new JdbcUserDetailsManager(dataSource);
//		manager.setUsersByUsernameQuery(null);
//		manager.setAuthoritiesByUsernameQuery(null);
//		return manager;
//	}

	@Bean
	public UserDetailsService userDetailsService(PasswordEncoder encoder) {
		var user = org.springframework.security.core.userdetails.User.withUsername("admin123")
				.password(encoder.encode("123456")).roles("ADMIN").build();
		
		var user1 = org.springframework.security.core.userdetails.User.withUsername("user123")
				.password(encoder.encode("123456")).roles("USER").build();

		return new org.springframework.security.provisioning.InMemoryUserDetailsManager(user, user1);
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
}
