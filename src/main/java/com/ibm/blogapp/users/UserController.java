package com.ibm.blogapp.users;

import java.net.URI;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.blogapp.common.dto.ErrorResponse;
import com.ibm.blogapp.dto.CreateUserDto;
import com.ibm.blogapp.dto.LoginUserRequest;
import com.ibm.blogapp.dto.UserResponseDto;
import com.ibm.blogapp.securtiy.JWTService;

@RestController
@RequestMapping("/users")
public class UserController {

	
	private final UserService service;
	private final JWTService jwtService;
	private final ModelMapper mapper;

	public UserController(UserService service, JWTService jwtService, ModelMapper mapper) {
		this.service = service;
		this.jwtService = jwtService;
		this.mapper = mapper;
	}

	@PostMapping("")
	public ResponseEntity<UserResponseDto> signUpUser(@RequestBody CreateUserDto body)
	{
		UserEntity savedUser= service.createUser(body);
		URI savedUri = URI.create("/users/"+savedUser.getId());
		var savedUserResponse = mapper.map(savedUser,UserResponseDto.class);
		savedUserResponse.setToken(jwtService.createJwt(savedUser.getId()));
		return ResponseEntity.created(savedUri).body(savedUserResponse);
	}
	
	@PostMapping("/login")
	public ResponseEntity<UserResponseDto> loginUser(@RequestBody LoginUserRequest dto)
	{
		UserEntity savedUser = service.loginUser(dto.getUsername(), dto.getPassword());
		URI savedUri = URI.create("/users/"+savedUser.getId());
		var savedUserResponse = mapper.map(savedUser,UserResponseDto.class);
		savedUserResponse.setToken(jwtService.createJwt(savedUser.getId()));
		return ResponseEntity.created(savedUri).body(savedUserResponse);
	}
	
	@ExceptionHandler({UserService.UserNotFoundException.class,
			UserService.InvalidCredientialsException.class})
	public ResponseEntity<ErrorResponse> handlesException(
	        Exception exception ) {
		
		String message;
		HttpStatus status;
		
		if(exception instanceof UserService.UserNotFoundException)
		{
			message=exception.getMessage();
			status = HttpStatus.NOT_FOUND;
		}
		else if(exception instanceof UserService.InvalidCredientialsException)
		{
			message=exception.getMessage();
			status = HttpStatus.UNAUTHORIZED;
		}
		else
		{
			message = "INTERNAL SERVER ERROR";
			status = HttpStatus.INTERNAL_SERVER_ERROR;
		}
		
		ErrorResponse error = new ErrorResponse();
		error.setMessage(message);
		
		return ResponseEntity.status(status).body(error);
	}
	
}
