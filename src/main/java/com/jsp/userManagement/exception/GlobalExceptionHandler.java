package com.jsp.userManagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.jsp.userManagement.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(DuplicateException.class)
	public ResponseEntity<ResponseStructure<String>> handleDuplicate(DuplicateException duplicateException) {
		ResponseStructure<String> responseStructure = new ResponseStructure<String>(HttpStatus.CONFLICT.value(), "duplicate values", duplicateException.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleNotFound(NotFoundException notFoundException) {
		ResponseStructure<String> responseStructure = new ResponseStructure<String>(HttpStatus.NOT_FOUND.value(), "not found", notFoundException.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
	}
	
	
	@ExceptionHandler(UnauthorizedException.class)
	public ResponseEntity<ResponseStructure<String>> handleUnauthorized(UnauthorizedException unauthorizedException) {
		ResponseStructure<String> responseStructure = new ResponseStructure<>(HttpStatus.UNAUTHORIZED.value(), "unauthorized", unauthorizedException.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.UNAUTHORIZED);
	}
	
	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<ResponseStructure<String>> handleDenied(AccessDeniedException accessDeniedException) {
		ResponseStructure<String> responseStructure = new ResponseStructure<>(HttpStatus.FORBIDDEN.value(), "access denied", accessDeniedException.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.FORBIDDEN);
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ResponseStructure<String>> handleValidation(MethodArgumentNotValidException methodArgumentNotValidException) {
		ResponseStructure<String> responseStructure = new ResponseStructure<>(HttpStatus.BAD_REQUEST.value(), "invalid arguments", methodArgumentNotValidException.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.BAD_REQUEST);
	}
	
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ResponseStructure<String>> handleOther(Exception exception) {
		ResponseStructure<String> responseStructure = new ResponseStructure<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "something went wrong", exception.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
	
	
}
