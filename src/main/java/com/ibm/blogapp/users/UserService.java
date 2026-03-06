package com.ibm.blogapp.users;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ibm.blogapp.dto.CreateUserDto;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder encoder;
	
	public UserService(UserRepository userRepository, PasswordEncoder encoder) {
		this.userRepository = userRepository;
		this.encoder = encoder;
	}

	public UserEntity createUser(CreateUserDto dto)
	{
		UserEntity newUser = new UserEntity();
		newUser.setUsername(dto.getUsername());
		newUser.setPassword(encoder.encode(dto.getPassword()));
		newUser.setEmail(dto.getEmail());
		if(dto.getBio() == null) {newUser.setBio("");}else{newUser.setBio(dto.getBio());};
		if(dto.getImage() == null) {newUser.setImage("");}else{newUser.setImage(dto.getImage());};
		
		return userRepository.save(newUser);
		
	}
	
	public UserEntity getUser(String username)
	{
		return userRepository.findByUsername(username);
	}
	
	public UserEntity getUser(Long userId)
	{
		return userRepository.findById(userId).orElse(null);
	}
	
	
	
	public UserEntity loginUser(String username,String password) 
	{
		UserEntity user = userRepository.findByUsername(username);
		if(user == null)
		{
			throw new UserNotFoundException(username);
		}
		boolean passMatch = encoder.matches(password, user.getPassword());
		if(!passMatch)
		{
			 throw new InvalidCredientialsException();
		}
		
		return user;
	}
	
	
	
	
	public static class UserNotFoundException extends IllegalArgumentException{
		
		public UserNotFoundException(String username) {
			super("User"+username+"Not Found Exception");
		}
		public UserNotFoundException(Long authorId) {
			super("User"+authorId+"Not Found Exception");
		}
		
	}
	
	public static class InvalidCredientialsException extends IllegalArgumentException{
		public InvalidCredientialsException() {
			// TODO Auto-generated constructor stub
			super("Invalid UserName or Password Combination");
		}
	}
	
}
