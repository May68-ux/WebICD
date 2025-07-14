package com.example.demo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecruitmentInfo {
	private boolean active;
    private String titleKey;
    private String description;
    private String noteKey;
	private Integer id;
	private String position;
    
}

