package com.jsp.userManagement.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.userManagement.dto.AssignRoleRequest;
import com.jsp.userManagement.dto.UserDto;
import com.jsp.userManagement.entity.User;
import com.jsp.userManagement.service.UserService;
import com.jsp.userManagement.utility.MapperClass;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/admin/users")
public class AdminController {
	
	private final UserService userService;
	private final MapperClass mapperClass;
	
	@PostMapping
	public ResponseEntity<UserDto> create(@RequestBody User user) {
		User use = userService.createUser(user);
		UserDto userDto = mapperClass.mapUserDto(use);
		return ResponseEntity.ok(userDto);
	}
	
//	@GetMapping
//	public List<UserDto> list() {
//		return userService.getAll()
//				.stream().map(user -> this.map(user)) //lambda instead of method references
//				.collect(Collectors.toList());
//	}
//	OR
	
	@GetMapping
	public List<UserDto> list() {
		List<User> users = userService.getAll(); //get all users
		List<UserDto> userDtos = new ArrayList<UserDto>();
		
		for(User user: users) {
			UserDto dto = mapperClass.mapUserDto(user);  //convert each user to userDto
			userDtos.add(dto); //add to the result list
		}
		return userDtos;  //return final list
	}
	
	@GetMapping("/{id}")
	public UserDto getById(@PathVariable int id) {
		User user = userService.getById(id);
		return mapperClass.mapUserDto(user);
	}
	
	@PutMapping("/{id}")
	public UserDto updateById(@PathVariable int id, @RequestBody User user) {
		User u = userService.updateUser(id, user);
		return mapperClass.mapUserDto(u);
	}
	
	@DeleteMapping("/{id}")
	public void deleteById(@PathVariable int id) {
		userService.deleteUser(id);
	}
	
	@GetMapping("/{id}/roles")
	public UserDto assignRoles(@PathVariable int id, @RequestBody AssignRoleRequest assignRoleRequest) {
		User user = userService.assignRoles(id, assignRoleRequest);
		return mapperClass.mapUserDto(user);
	}
}
