//package com.example.demo.controller.admin;
//
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//
//import com.example.demo.controller.NewsController;
//import com.example.demo.dto.NewsArticle;
//
//import java.util.Optional;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/cms-user/news")
//public class NewsAdminController {
//
//	
//    @GetMapping
//    @PreAuthorize("hasRole('ADMIN')")
//    public String listNews(Model model) {
//        model.addAttribute("newsList", NewsController.newsList);
//        return "cms-user/news-list";
//    }
//
//    @GetMapping("/create")
//    @PreAuthorize("hasRole('ADMIN')")
//    public String createForm(Model model) {
//        model.addAttribute("newsArticle", new NewsArticle());
//        return "cms-user/news-form";
//    }
//
//    @PostMapping("/save")
//    @PreAuthorize("hasRole('ADMIN')")
//    public String saveNews(@ModelAttribute NewsArticle newsArticle) {
//        if (newsArticle.getId() == null) {
//            newsArticle.setId(System.currentTimeMillis());
//            NewsController.newsList.add(newsArticle);
//        } else {
//            // update
//            Optional<NewsArticle> opt = NewsController.newsList.stream()
//                .filter(n -> n.getId().equals(newsArticle.getId()))
//                .findFirst();
//            if (opt.isPresent()) {
//                int idx = NewsController.newsList.indexOf(opt.get());
//                NewsController.newsList.set(idx, newsArticle);
//            }
//        }
//        return "redirect:/cms-user/news";
//    }
//
//    @GetMapping("/edit/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
//    public String editForm(@PathVariable Long id, Model model) {
//        NewsController.newsList.stream()
//            .filter(n -> n.getId().equals(id))
//            .findFirst()
//            .ifPresent(n -> model.addAttribute("newsArticle", n));
//        return "cms-user/news-form";
//    }
//
//    @GetMapping("/delete/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
//    public String delete(@PathVariable Long id) {
//        NewsController.newsList.removeIf(n -> n.getId().equals(id));
//        return "redirect:/cms-user/news";
//    }
//}
