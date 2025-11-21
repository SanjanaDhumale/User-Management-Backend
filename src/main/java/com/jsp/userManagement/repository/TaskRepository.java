package com.jsp.userManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.userManagement.entity.Task;
import com.jsp.userManagement.entity.User;

public interface TaskRepository extends JpaRepository<Task, Integer>{
	
	List<Task> findByUser(User user);
}
