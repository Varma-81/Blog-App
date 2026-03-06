package com.ibm.blogapp.dto;

import jakarta.annotation.Nonnull;

public class LoginUserRequest {

	@Nonnull
	private String username;
	
	@Nonnull
	private String password;
	
	
	public LoginUserRequest() {
		// TODO Auto-generated constructor stub
	}
	
	public LoginUserRequest(String username, String password) {
		this.username = username;
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
}
