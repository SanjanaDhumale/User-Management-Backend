package com.jsp.userManagement.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jsp.userManagement.dao.RoleDao;
import com.jsp.userManagement.entity.Role;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class RoleService {
	
	private final RoleDao roleDao;
	
	public Role getOrCreate(String name) {
		return roleDao.findByName(name).orElseGet(() -> roleDao.save(new Role(name)));
	}
	
	public List<Role> findAll() {
		return roleDao.findAll();
	}
}
