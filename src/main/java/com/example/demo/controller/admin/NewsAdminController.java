package com.example.demo.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.controller.NewsController;
import com.example.demo.model.NewsArticle;
import java.util.Optional;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/news")
public class NewsAdminController {

    @GetMapping
    public String listNews(Model model) {
        model.addAttribute("newsList", NewsController.newsList);
        return "admin/news-list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("newsArticle", new NewsArticle());
        return "admin/news-form";
    }

    @PostMapping("/save")
    public String saveNews(@ModelAttribute NewsArticle newsArticle) {
        if (newsArticle.getId() == null) {
            newsArticle.setId(System.currentTimeMillis());
            NewsController.newsList.add(newsArticle);
        } else {
            // update
            Optional<NewsArticle> opt = NewsController.newsList.stream()
                .filter(n -> n.getId().equals(newsArticle.getId()))
                .findFirst();
            if (opt.isPresent()) {
                int idx = NewsController.newsList.indexOf(opt.get());
                NewsController.newsList.set(idx, newsArticle);
            }
        }
        return "redirect:/admin/news";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        NewsController.newsList.stream()
            .filter(n -> n.getId().equals(id))
            .findFirst()
            .ifPresent(n -> model.addAttribute("newsArticle", n));
        return "admin/news-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        NewsController.newsList.removeIf(n -> n.getId().equals(id));
        return "redirect:/admin/news";
    }
}
