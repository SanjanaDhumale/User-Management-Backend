package com.jsp.userManagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateTaskRequest {
	
	@NotBlank
	private String title;
	private String description;
	
	@NotNull
	private int userId;
}
