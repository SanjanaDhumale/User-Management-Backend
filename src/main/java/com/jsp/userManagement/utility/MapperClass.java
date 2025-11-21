package com.jsp.userManagement.utility;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.jsp.userManagement.dto.TaskDto;
import com.jsp.userManagement.dto.UserDto;
import com.jsp.userManagement.entity.Task;
import com.jsp.userManagement.entity.User;

@Component
public class MapperClass {
	
	//You don't want to return the raw entity direct;y (because it might 
	//expose sensitive data like password)
	//Instead, you return a DTO(Data Transfer Object) that contains only safe,
	//necessary fields (like id, name, email, roles).
	
	public UserDto mapUserDto(User user) {
		return new UserDto(user.getId(), user.getName(), user.getEmail(), 
				user.getRoles().stream().map(role -> role.getName()).collect(Collectors.toSet()));
		
		//user.getRoles() : Gets all roles for this user.Example: [Role(id]
		//n
	}
	
	
	public TaskDto mapTaskDto(Task task) {
		return new TaskDto(task.getId(), task.getTitle(), task.getDescription(), task.getTaskStatus(),
				task.getUser().getId(), task.getUser().getEmail());
	}
}
