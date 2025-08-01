package com.example.demo.services.application;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.demo.dto.NewsArticle;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class NewsService {

	private final ObjectMapper objectMapper;
	private final Path newsJsonPath;

//	public NewsService(ObjectMapper objectMapper) {
//		this.objectMapper = objectMapper;
//		this.newsJsonPath = Paths.get(System.getProperty("user.dir"), "uploads", "news.json");
//	}
	public NewsService(ObjectMapper objectMapper,
			@Value("${news.json-path:/tmp/uploads/news.json}") String newsJsonPathStr) throws IOException {
		this.objectMapper = objectMapper;
		this.newsJsonPath = Paths.get(newsJsonPathStr);
		ensureFileExists(this.newsJsonPath);
	}

	private void ensureFileExists(Path path) throws IOException {
		if (!Files.exists(path.getParent())) {
			Files.createDirectories(path.getParent());
		}
		if (!Files.exists(path)) {
			Files.createFile(path);
			Files.writeString(path, "[]"); // JSON mảng rỗng
		}
	}

	public List<NewsArticle> getAllNews() {
		try {
			File file = newsJsonPath.toFile();
			if (!file.exists()) {
				return new ArrayList<>();
			}
			return objectMapper.readValue(file, new TypeReference<List<NewsArticle>>() {
			});
		} catch (IOException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public NewsArticle getNewsById(Long id) {
		return getAllNews().stream().filter(n -> n.getId() != null && n.getId().equals(id)).findFirst()
				.orElse(new NewsArticle());
	}

	public void saveNewsArticle(NewsArticle article) {
		List<NewsArticle> allNews = getAllNews();

		if (article.getId() == null || article.getId() == 0L) { // thêm mới
			Long newId = allNews.stream().filter(n -> n.getId() != null).mapToLong(NewsArticle::getId).max().orElse(0L)
					+ 1;
			article.setId(newId);
			allNews.add(article);
		} else { // cập nhật
			allNews = allNews.stream().map(n -> n.getId().equals(article.getId()) ? article : n)
					.collect(Collectors.toList());
		}

		try {
			objectMapper.writerWithDefaultPrettyPrinter().writeValue(newsJsonPath.toFile(), allNews);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void deleteNewsById(Long id) {
		List<NewsArticle> allNews = getAllNews().stream().filter(n -> !n.getId().equals(id))
				.collect(Collectors.toList());

		try {
			objectMapper.writerWithDefaultPrettyPrinter().writeValue(newsJsonPath.toFile(), allNews);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
