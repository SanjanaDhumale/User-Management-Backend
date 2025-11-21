package com.jsp.userManagement;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.jsp.userManagement.entity.Role;
import com.jsp.userManagement.entity.User;
import com.jsp.userManagement.service.RoleService;
import com.jsp.userManagement.service.TaskService;
import com.jsp.userManagement.service.UserService;

@SpringBootApplication
public class UserManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserManagementApplication.class, args);
	}
	
//	@Bean
//	CommandLineRunner seed(RoleService roleService, UserService userService, TaskService taskService) {
//		return args -> {
//			roleService.getOrCreate("ADMIN");
//			roleService.getOrCreate("MANAGER");
//			roleService.getOrCreate("USER");
//			
//			User admin = userService.createUser(new User("Admin", "admin@acme.com", "Admin@123", Set.of(new Role("ADMIN"))));
//			
//			
//		};
//	}

}
