package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewsArticle {
    private Long id;
    
    @NotBlank(message = "Title không được để trống")
    @Size(max = 255, message = "Title không được dài quá 255 ký tự")
    private String title;
    
    @NotBlank(message = "Date không được để trống")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Date phải có định dạng YYYY-MM-DD")
    private String date;
    
    @NotBlank(message = "Summary không được để trống")
    @Size(max = 500, message = "Summary không được dài quá 500 ký tự")
    private String summary;  // mô tả ngắn
    
    @NotBlank(message = "Content không được để trống")
    private String content;  // thêm trường content nếu cần
    
    @Size(max = 500, message = "URL không được dài quá 500 ký tự")
    private String url;
}
