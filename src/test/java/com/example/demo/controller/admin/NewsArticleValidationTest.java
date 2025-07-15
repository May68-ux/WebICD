package com.example.demo.controller.admin;

import com.example.demo.dto.NewsArticle;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class NewsArticleValidationTest {

	private static ValidatorFactory validatorFactory;
	private static Validator validator;

	@BeforeAll
	public static void setUp() {
		validatorFactory = Validation.buildDefaultValidatorFactory();
		validator = validatorFactory.getValidator();
	}

	@AfterAll
	public static void tearDown() {
		validatorFactory.close();

	}

	@Test
	public void testInvalidDateFormat() {
		NewsArticle article = new NewsArticle(1L, "Valid Title", "15-07-2025", // Sai định dạng date
				"Valid summary", "Valid content", "https://example.com");

		Set<ConstraintViolation<NewsArticle>> violations = validator.validate(article);

		assertFalse(violations.isEmpty(), "Phải có lỗi validate với định dạng date sai");
		boolean hasDateError = violations.stream()
				.anyMatch(v -> v.getPropertyPath().toString().equals("date") && v.getMessage().contains("YYYY-MM-DD"));
		assertTrue(hasDateError, "Phải có lỗi định dạng date");
		
		violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));

	}

	@Test
	public void testBlankTitle() {
		NewsArticle article = new NewsArticle(2L, "    ", // Blank title (chỉ dấu cách)
				"2025-07-15", "Valid summary", "Valid content", "https://example.com");

		Set<ConstraintViolation<NewsArticle>> violations = validator.validate(article);

		assertFalse(violations.isEmpty(), "Phải có lỗi validate với title blank");
		boolean hasTitleError = violations.stream().anyMatch(
				v -> v.getPropertyPath().toString().equals("title") && v.getMessage().contains("không được để trống"));
		assertTrue(hasTitleError, "Phải có lỗi title blank");
		
		violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));

	}

	@Test
	public void testNullContent() {
		NewsArticle article = new NewsArticle();
		article.setId(3L);
		article.setTitle("Valid Title");
		article.setDate("2025-07-15");
		article.setSummary("Valid summary");
		article.setContent(null); // Null content -> lỗi
		article.setUrl("https://example.com");

		Set<ConstraintViolation<NewsArticle>> violations = validator.validate(article);

        assertFalse(violations.isEmpty(), "Phải có lỗi validate với content null");
		boolean hasContentError = violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("content")
				&& v.getMessage().contains("không được để trống"));
        assertTrue(hasContentError, "Phải có lỗi content null");
//		assertTrue(violations.isEmpty());
        
        violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));


	}

	@Test
	public void testValidNewsArticle() {
		NewsArticle article = new NewsArticle(1L, "Tiêu đề hợp lệ", "2025-07-15", "Đây là tóm tắt ngắn",
				"Nội dung đầy đủ của bài báo", "https://example.com/news");

		Set<ConstraintViolation<NewsArticle>> violations = validator.validate(article);
		assertTrue(violations.isEmpty(), "Không được có lỗi validate với dữ liệu hợp lệ");
		
		violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));

	}

	@Test
	void whenTitleIsBlank_thenValidationFails() {
		NewsArticle news = new NewsArticle();
		news.setTitle(""); // blank title
		news.setContent("Valid content");

		Set<ConstraintViolation<NewsArticle>> violations = validator.validate(news);
		assertFalse(violations.isEmpty());

		boolean found = violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("title"));
		assertTrue(found, "Expected validation error on 'title'");
		
		violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));

	}

	@Test
	void whenContentIsNull_thenValidationFails() {
		NewsArticle news = new NewsArticle();
		news.setTitle("Valid Title");
		news.setContent(null); // null content

		Set<ConstraintViolation<NewsArticle>> violations = validator.validate(news);
		assertFalse(violations.isEmpty());

		boolean found = violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("content"));
		assertTrue(found, "Expected validation error on 'content'");
		
		violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));

	}
}
