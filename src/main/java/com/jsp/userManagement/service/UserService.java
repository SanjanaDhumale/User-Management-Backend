package com.jsp.userManagement.service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jsp.userManagement.dao.RoleDao;
import com.jsp.userManagement.dao.UserDao;
import com.jsp.userManagement.dto.AssignRoleRequest;
import com.jsp.userManagement.dto.UserDto;
import com.jsp.userManagement.entity.Role;
import com.jsp.userManagement.entity.User;
import com.jsp.userManagement.exception.DuplicateException;
import com.jsp.userManagement.exception.NotFoundException;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class UserService {
	
	private final UserDao userDao;
	private final RoleDao roleDao;
	private final PasswordEncoder passwordEncoder;

	public User createUser(User user) {
		//checking whether user with same email present or not
		if(userDao.existsByEmail(user.getEmail()))
			throw new DuplicateException("Email already exists");
		
		//encoding the password (which means password will not be stored directly)
		//it'll be stored in hashing format(encrypted format)
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		//checking whether user at the time of passing his details whether he is entering 
		//roles or not
		if(user.getRoles() != null && !user.getRoles().isEmpty()) {
			//create a new hashset of roles
			Set<Role> roles = new HashSet<>();
			//iterate the user.getRoles whatever the user is entering is in the json object
			//and store it in a variable
			for(Role role : user.getRoles()) {
				//here we're calling the roles.add() which means (Set.add()), 
				//for this we're first checking whether the role whatever the user is passing in the json
				//is already present in the json or not by using findByName of the roleDao class
				//if not present then we're creating the role with name, which is given by user and 
				//we're fetching that back by using orElseGet()
				roles.add(roleDao.findByName(role.getName()).orElseGet(() -> roleDao.save(new Role(role.getName()))));
			}
			user.setRoles(roles);
		}
		return userDao.save(user);
	}

	@Transactional(readOnly = true)
	public List<User> getAll() {
		return userDao.findAll();
	}

	@Transactional(readOnly = true)
	public User getById(int id) {
		//return userDao.findById(id).orElseThrow(()-> new NotFoundException("user not found")
//		OR
		Optional<User> optional = userDao.findById(id);
		if(optional.isPresent()) 
			return optional.get();
		throw new NotFoundException("User with the Id:"+ id  + "does not exists");
	}
	
	@Transactional(readOnly = true)
	public User getByEmail(String email) {
		return userDao.findByEmail(email).orElseThrow(() -> new NotFoundException("User not found"));
	}
	
//	public User updateUser(int id, User user) {
//		User u = userDao.findById(id).orElseThrow(() -> new NotFoundException("user not found"));
//		if(user.getEmail() != null && !user.getEmail().equals(u.getEmail()) && userDao.existsByEmail(user.getEmail()))
//			throw new DuplicateException("Email already exists");
//		if(user.getName() != null) 
//			u.setName(user.getName());
//		if(user.getEmail() != null) 
//			u.setEmail(user.getEmail());
//		return userDao.save(u);
//	}
//	OR
	
	public User updateUser(int id, User user) {
		//check whether the user with passed id is present or not
		Optional<User> optional = userDao.findById(id);
		if(optional.isPresent()) {
			User use = optional.get();
			//only runs if
			//a new email is provided (user.getEmail() is null)
			//Another user with the same emailalready existsin the DB (userDao.existsByEmail(user.getEmail))
			if(user.getEmail() != null && !user.getEmail().equals(use.getEmail()) && userDao.existsByEmail(user.getEmail()))
					throw new DuplicateException("Email " + user.getEmail() + " already exists");
			//if a new name is given + update the user's name
			if(user.getName() != null) 
				use.setName(user.getName());
			//if a new email is given + update the user's email
			if(user.getEmail() != null) 
				use.setEmail(user.getEmail());
			return userDao.save(use);
		}
		throw new NotFoundException("User with the id: " + user.getId() + " does not exists");
	}

	public void deleteUser(int id) {
		if(userDao.findById(id).isEmpty()) 
			throw new NotFoundException("User not found");
		userDao.deleteById(id);
	}

	public User assignRoles(int id, AssignRoleRequest assignRoleRequest) {
		User u = getById(id);  //fetch user from DB
		Set<Role> roles = new HashSet<>();
		Set<String> set = assignRoleRequest.getRoles();
		
		for(String role: set) {
			//find role by name, or create a new one if it does'nt exists
			roles.add(roleDao.findByName(role).orElseGet(() -> roleDao.save(new Role(role))));
		}
		
		u.setRoles(roles);  //update user's role
		return userDao.save(u); //save user with new roles
	}

	

}
