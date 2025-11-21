package com.jsp.userManagement.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.userManagement.dto.TaskDto;
import com.jsp.userManagement.dto.UserDto;
import com.jsp.userManagement.entity.User;
import com.jsp.userManagement.security.SecurityUser;
import com.jsp.userManagement.service.UserService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {
	
	private final UserService userService;
	
	@GetMapping("/me")
	public UserDto me(Authentication auth) {
		SecurityUser su = (SecurityUser)auth.getPrincipal();
		User u = userService.getByEmail(su.getUsername());
		UserDto dto = new UserDto();
		dto.setId(u.getId());
		dto.setName(u.getName());
		dto.setEmail(u.getEmail());
		dto.setRoles(u.getRoles().stream().map(r -> r.getName()).collect(Collectors.toSet()));
		return dto;
	}
	
	@GetMapping("/me/tasks") 
	public List<TaskDto> myTasks(Authentication auth) {
		SecurityUser su = (SecurityUser)auth.getPrincipal();
		User u = userService.getByEmail(su.getUsername());
		return u.getTasks().stream().map(t -> {
			TaskDto dto = new TaskDto();
			dto.setId(t.getId());
			dto.setTitle(t.getTitle());
			dto.setDescription(t.getDescription());
			dto.setStatus(t.getTaskStatus());
			dto.setAssignedUserId(u.getId());
			dto.setAssignedUserEmail(u.getEmail());
			return dto;
		}).toList();
	}
}
