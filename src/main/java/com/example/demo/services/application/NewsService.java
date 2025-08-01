package com.example.demo.services.application;

import com.example.demo.dto.NewsArticle;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NewsService {

    private final ObjectMapper objectMapper;
    private final File newsFile;

    public NewsService(ObjectMapper objectMapper, @Value("${news.json-path}") String newsJsonPath) {
        this.objectMapper = objectMapper;
        this.newsFile = new File(newsJsonPath);
    }

    public List<NewsArticle> getAllNews() {
        try {
            if (!newsFile.exists()) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(newsFile, new TypeReference<List<NewsArticle>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public NewsArticle getNewsById(Long id) {
        return getAllNews().stream()
                .filter(n -> n.getId() != null && n.getId().equals(id))
                .findFirst()
                .orElse(new NewsArticle());
    }

    public void saveNewsArticle(NewsArticle article) {
        List<NewsArticle> allNews = getAllNews();
        if (article.getId() == null || article.getId() == 0L) {
            Long newId = allNews.stream()
                    .filter(n -> n.getId() != null)
                    .mapToLong(NewsArticle::getId)
                    .max()
                    .orElse(0L) + 1;
            article.setId(newId);
            allNews.add(article);
        } else {
            allNews = allNews.stream()
                    .map(n -> n.getId().equals(article.getId()) ? article : n)
                    .collect(Collectors.toList());
        }

        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(newsFile, allNews);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteNewsById(Long id) {
        List<NewsArticle> updatedNews = getAllNews().stream()
                .filter(n -> !n.getId().equals(id))
                .collect(Collectors.toList());
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(newsFile, updatedNews);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
