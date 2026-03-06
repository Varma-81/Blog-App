package com.ibm.blogapp.security;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import com.ibm.blogapp.securtiy.JWTService;

public class JWTServiceTest {
	
	JWTService jwtService = new JWTService();
	
	@Test
	public void canCreateJwtFromUserId()
	{
		var jwt = jwtService.createJwt(100L);
		
		assertNotNull(jwt);
		
	}
	
}
