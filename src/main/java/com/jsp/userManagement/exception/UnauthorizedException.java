package com.jsp.userManagement.exception;

import lombok.Data;

@Data
public class UnauthorizedException extends RuntimeException{
	
	private String message;
}
