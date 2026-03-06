package com.ibm.blogapp.securtiy;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationConverter;

import jakarta.servlet.http.HttpServletRequest;

public class JWTAuthenticationConverter implements AuthenticationConverter{

	@Override
	public @Nullable Authentication convert(HttpServletRequest request) {
		// TODO Auto-generated method stub
		
		var authHeader = request.getHeader("Authorization");
		if(authHeader == null || !authHeader.startsWith("Bearer "))
		{
			return null;
		}
		
		var jwt = authHeader.substring(7);
		return new JWTAuthentication(jwt);
		
	}

}
