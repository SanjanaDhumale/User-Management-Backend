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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.userManagement.dto.CreateTaskRequest;
import com.jsp.userManagement.dto.TaskDto;
import com.jsp.userManagement.dto.UpdateTaskRequest;
import com.jsp.userManagement.dto.UserDto;
import com.jsp.userManagement.entity.Task;
import com.jsp.userManagement.entity.User;
import com.jsp.userManagement.service.TaskService;
import com.jsp.userManagement.service.UserService;
import com.jsp.userManagement.utility.MapperClass;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/manager")
@AllArgsConstructor
public class ManagerController {
	
	private final TaskService taskService;
	private final UserService userService;
	private final MapperClass mapperClass;
	
	@GetMapping("/users")
	public List<UserDto> getAll() {
		List<User> users = userService.getAll();  //get all users
		List<UserDto> userDtos = new ArrayList<UserDto>();
		
		for(User user: users) {
			UserDto dto = mapperClass.mapUserDto(user); //convert each User to UserDto
			userDtos.add(dto); //add to the result list
		}
		return userDtos; //return final list
	}
	
	@PostMapping("/tasks")
	public ResponseEntity<TaskDto> createTask(@Valid @RequestBody CreateTaskRequest createTaskRequest) {
		Task task = taskService.create(createTaskRequest);
		TaskDto taskDto = mapperClass.mapTaskDto(task);
		return ResponseEntity.ok(taskDto);
	}
	
	@PutMapping("/tasks/{id}")
	public TaskDto updateTask(@PathVariable int id, @RequestBody UpdateTaskRequest updateTaskRequest) {
		Task task = taskService.update(id, updateTaskRequest);
		TaskDto taskDto = mapperClass.mapTaskDto(task);
		return taskDto;
	}
	
	@GetMapping("/tasks")
	public List<TaskDto> listTasks(@RequestParam(required = false) int userId) {
		List<Task> tasks = userId == 0 ? taskService.getAll() : taskService.getByUser(userId);
//		return tasks.stream().map(this::map).collect(Collectors.toList());
//		OR
		
		List<TaskDto> taskDtos = new ArrayList<TaskDto>();
		
		for(Task task : tasks) {
			TaskDto dto = mapperClass.mapTaskDto(task);
			taskDtos.add(dto);
		}
		return taskDtos;
	}
	
	@DeleteMapping("/tasks/{id}")
	public void deleteTask(@PathVariable int id) {
		taskService.delete(id);
	}
	
}
