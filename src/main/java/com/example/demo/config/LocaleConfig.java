package com.example.demo.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Locale;

/**
 * Cấu hình đa ngôn ngữ (i18n) cho ứng dụng Spring Boot. Thiết lập mặc định là
 * tiếng Việt, hỗ trợ thay đổi qua query string.
 */
@Configuration
public class LocaleConfig implements WebMvcConfigurer {

	/**
	 * Cấu hình bean để xác định locale mặc định.
	 *
	 * @return SessionLocaleResolver với ngôn ngữ mặc định là "vi"
	 */
	@Bean
	LocaleResolver localeResolver() {
		SessionLocaleResolver slr = new SessionLocaleResolver();
		slr.setDefaultLocale(Locale.forLanguageTag("vi-VN")); // mặc định là tiếng Việt
		return slr;
	}

	/**
	 * Interceptor để thay đổi ngôn ngữ theo tham số trên URL (?lang=vi).
	 *
	 * @return LocaleChangeInterceptor
	 */
	@Bean
	LocaleChangeInterceptor localeChangeInterceptor() {
		LocaleChangeInterceptor lci = new LocaleChangeInterceptor();
		lci.setParamName("lang"); // đổi ngôn ngữ bằng ?lang=vi
		return lci;
	}

	/**
	 * Đăng ký interceptor xử lý đổi ngôn ngữ vào chuỗi Interceptor.
	 *
	 * @param registry InterceptorRegistry
	 */
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(localeChangeInterceptor());
	}

	/**
	 * Cấu hình message source đọc file messages.properties trong classpath.
	 *
	 * @return ReloadableResourceBundleMessageSource
	 */
	@Bean
	MessageSource messageSource() {
		ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
		messageSource.setBasename("classpath:messages");
		messageSource.setDefaultEncoding("UTF-8");
		return messageSource;
	}
}
