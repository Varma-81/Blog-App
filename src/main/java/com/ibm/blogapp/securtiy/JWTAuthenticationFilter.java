package com.ibm.blogapp.securtiy;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationFilter;

public class JWTAuthenticationFilter extends AuthenticationFilter{

	
	public JWTAuthenticationFilter(JWTAuthenticationManager authenticationManager) {
		super(authenticationManager,new JWTAuthenticationConverter());
		
		this.setSuccessHandler((request,response,authentication)->
		SecurityContextHolder.getContext().setAuthentication(authentication));
	}

}
