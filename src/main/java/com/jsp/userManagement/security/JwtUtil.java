package com.jsp.userManagement.security;

import java.security.Key;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private final Key key;
	private final int expirationMillis;
	
	
	public JwtUtil(@Value("${app.jwt.secret}") String secret,
			@Value("${app.jwt.expiration-millis}") int expirationMillis) {
		super();
		this.key = Keys.hmacShaKeyFor(secret.getBytes());
		this.expirationMillis = expirationMillis;
	}
	
	public String generateToken(String subjectEmail, Collection<String> roles) {
		long now = System.currentTimeMillis();
		Map<String, Object> claims = new HashMap<>();
		claims.put("roles", roles);
		
		return Jwts.builder().setClaims(claims).setSubject(subjectEmail).setAudience(subjectEmail).setIssuedAt(new Date(now)).setExpiration(new Date(now + expirationMillis)).signWith(key, SignatureAlgorithm.HS256).compact();
	}
	
	public String getSubject(String token) {
		return parse(token).getBody().getSubject();
	}
	
	public List<String> getRoles(String token) {
		Object r = parse(token).getBody().get("roles");
		if(r instanceof Collection<?> c) {
			return c.stream().map(Object::toString).collect(Collectors.toList());
		}
		return List.of();
	}
	
	public boolean isValid(String token) {
		try {
			parse(token);
			return true;
		}
		catch(JwtException | IllegalArgumentException e) {
			return false;
		}
	}
	
	
	private Jws<Claims> parse(String token) {
		return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
	}
	
}
