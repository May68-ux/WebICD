package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecruitmentInfo {
	private boolean active;

	@NotBlank(message = "Title is required")
	@Size(max = 255, message = "Title must be less than 255 characters")
	private String titleKey;

	@NotBlank(message = "Description is required")
	private String description;

	@Size(max = 500, message = "Note must be less than 500 characters")
	private String noteKey;

	private Integer id;

	@NotBlank(message = "Position is required")
	@Size(max = 100, message = "Position must be less than 100 characters")
	private String position;

}
