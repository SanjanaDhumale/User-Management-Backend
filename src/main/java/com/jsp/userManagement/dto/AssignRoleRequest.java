package com.jsp.userManagement.dto;

import java.util.Set;

import lombok.Data;

@Data
public class AssignRoleRequest {
	
	private Set<String> roles;
}
