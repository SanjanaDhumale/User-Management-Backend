package com.jsp.userManagement.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jsp.userManagement.dao.TaskDao;
import com.jsp.userManagement.dao.UserDao;
import com.jsp.userManagement.dto.CreateTaskRequest;
import com.jsp.userManagement.dto.UpdateTaskRequest;
import com.jsp.userManagement.entity.Task;
import com.jsp.userManagement.entity.User;
import com.jsp.userManagement.exception.NotFoundException;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class TaskService {
	
	private final TaskDao taskDao;
	private final UserDao userDao;

	public Task create(CreateTaskRequest createTaskRequest) {
		User user = userDao.findById(createTaskRequest.getUserId()).orElseThrow(() -> new NotFoundException(
				"User with the id: " +createTaskRequest.getUserId() + " does not exists"));
		Task task = new Task(createTaskRequest.getTitle(), createTaskRequest.getDescription(), user);
		return taskDao.save(task);
	}

	public Task update(int id, UpdateTaskRequest updateTaskRequest) {
		Task task = taskDao.findById(id)
				.orElseThrow(() -> new NotFoundException("Task with the id: " + id + " does not exists"));
		
		User user = userDao.findById(updateTaskRequest.getUserId()).orElseThrow(() -> new NotFoundException("User with the id: " + updateTaskRequest.getUserId() + " does not exists"));
		
		task.setUser(user);
		if(updateTaskRequest.getTitle() != null) 
			task.setTitle(updateTaskRequest.getTitle());
		if(updateTaskRequest.getDescription() != null) 
			task.setDescription(updateTaskRequest.getDescription());
		if(updateTaskRequest.getStatus() != null)
			task.setTaskStatus(updateTaskRequest.getStatus());
		
		return taskDao.save(task);
	}
	
	@Transactional(readOnly = true)
	public Task getById(int id) {
		return taskDao.findById(id).orElseThrow(() -> new NotFoundException("Task with the id: " + id + " does not exists"));
	}

	@Transactional(readOnly = true)
	public List<Task> getAll() {
		return taskDao.findAll();
	}
	
	@Transactional(readOnly = true)
	public List<Task> getByUser(int id) {
		User user = userDao.findById(id)
				.orElseThrow(() -> new NotFoundException("User with the id " + id + " does not exists"));
		return taskDao.findByAssignedTo(user);
	}

	public void delete(int id) {
		if(taskDao.findById(id).isEmpty())
			throw new NotFoundException("Task with the id: " + id + " does not exists");
		taskDao.deleteById(id);
	}

}
