package com.jsp.userManagement.security;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.jsp.userManagement.entity.Role;
import com.jsp.userManagement.entity.User;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class SecurityUser implements UserDetails{
	
	private final User user;
	
	public static SecurityUser from(User user) {
		return new SecurityUser(user);
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
//		return user.getRoles().stream()
//				.map(Role :: getName)
//				.map(r -> new SimpleGrantedAuthority("ROLE_" + r))
//				.collect(Collectors.toSet());
		
		//OR
		Set<GrantedAuthority> authorities = new HashSet<>();
		
		for(Role role : user.getRoles()) {
			String roleName = role.getName();  //e.g "ADMIN"
			GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + roleName);
			authorities.add(authority);
		}
		return authorities;
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return user.getEmail();
	}
	
	@Override
	public boolean isAccountNonExpired() {
		return true;
	}
	
	@Override
	public boolean isAccountNonLocked() {
		return true;
	}
	
	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}
	
	@Override
	public boolean isEnabled() {
		return true;
	}
	
	public int getId() {
		return user.getId();
	}
	
	public User getUser() {
		return user;
	}
	
	
}
