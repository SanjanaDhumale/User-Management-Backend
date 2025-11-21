package com.jsp.userManagement.controller;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.userManagement.dto.LoginRequest;
import com.jsp.userManagement.dto.LoginResponse;
import com.jsp.userManagement.dto.RegisterRequest;
import com.jsp.userManagement.dto.UserDto;
import com.jsp.userManagement.entity.Role;
import com.jsp.userManagement.entity.User;
import com.jsp.userManagement.security.JwtUtil;
import com.jsp.userManagement.security.SecurityUser;
import com.jsp.userManagement.service.UserService;
import com.jsp.userManagement.utility.MapperClass;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {
	
	private final AuthenticationManager authManager;
	private final JwtUtil jwtUtil;
	private final UserService userService;
	private final MapperClass mapperClass;
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req) {
		Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
		
		SecurityContextHolder.getContext().setAuthentication(auth);
		
		SecurityUser su =(SecurityUser) auth.getPrincipal();
		
		var roles = su.getAuthorities().stream().map(a -> a.getAuthority().replace("ROLE_", ""))
		.collect(Collectors.toSet());
		
		String token = jwtUtil.generateToken(su.getUsername(), roles);
		
		long exp = System.currentTimeMillis() + 0; //client uses exp token if needed
		return ResponseEntity.ok(new LoginResponse(token, exp));
	}
	
	@PostMapping("/register")
	public ResponseEntity<UserDto> register(@Valid @RequestBody RegisterRequest registerRequest) {
		User user = new User(registerRequest.getName(), registerRequest.getEmail(), registerRequest.getPassword(), Set.of(new Role("USER")));
		User u = userService.createUser(user);
		UserDto userDto = mapperClass.mapUserDto(u);
		return ResponseEntity.ok(userDto);
	}
	
	
}
