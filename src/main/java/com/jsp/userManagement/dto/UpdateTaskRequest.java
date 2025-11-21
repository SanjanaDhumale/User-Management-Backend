package com.jsp.userManagement.dto;

import com.jsp.userManagement.entity.TaskStatus;

import lombok.Data;

@Data
public class UpdateTaskRequest {
	
	private String title;
	private String description;
	private TaskStatus status;  //PENDING, IN_PROGRESS, DONE
	private int userId; //optional reassign
}
