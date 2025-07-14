package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewsArticle {
    private Long id;
    private String title;
    private String date;
    private String summary;  // mô tả ngắn
    private String content;  // thêm trường content nếu cần
    private String url;
}
