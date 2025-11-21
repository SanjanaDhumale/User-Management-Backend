package com.jsp.userManagement.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.jsp.userManagement.entity.Role;
import com.jsp.userManagement.repository.RoleRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class RoleDao {
	
	private final RoleRepository roleRepository;
	
	public Role save(Role role) {
		return roleRepository.save(role);
	}

	public Optional<Role> findByName(String name) {
		return roleRepository.findByName(name);
	}

	public List<Role> findAll() {
		return roleRepository.findAll();
	}

}
