package com.jsp.userManagement.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.jsp.userManagement.entity.Task;
import com.jsp.userManagement.entity.User;
import com.jsp.userManagement.repository.TaskRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class TaskDao {
	
	private final TaskRepository taskRepository;
	
	public Task save(Task task) {
		return taskRepository.save(task);
	}

	public Optional<Task> findById(int id) {
		return taskRepository.findById(id);
	}

	public List<Task> findAll() {
		return taskRepository.findAll();
	}

	public List<Task> findByAssignedTo(User user) {
		return taskRepository.findByUser(user);
	}

	public void deleteById(int id) {
		taskRepository.deleteById(id);
	}

	

}
