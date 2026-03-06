package com.ibm.blogapp.dto;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;

public class CreateUserDto {

	@Nonnull
	private String username;
	
	@Nonnull
	private String password;
	
	@Nonnull
	private String email;
	
	@Nullable
	private String bio;
	
	@Nullable
	private String image;
	
	public CreateUserDto() {
		// TODO Auto-generated constructor stub
	}
	

	public CreateUserDto(String username, String password, String email, String bio, String image) {
		this.username = username;
		this.password = password;
		this.email = email;
		this.bio = bio;
		this.image = image;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}
	
}
