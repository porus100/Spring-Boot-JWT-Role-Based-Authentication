package com.ashu.spring.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashu.spring.security.requestDTO.UserLoginRequest;
import com.ashu.spring.security.requestDTO.UserRegisterRequest;
import com.ashu.spring.security.responseDTO.LoginResponse;
import com.ashu.spring.security.responseDTO.SignupResponse;
import com.ashu.spring.security.service.AuthenticationService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthenticationController {
	@Autowired
	AuthenticationService service;
	
	@PostMapping("/signup")
	public ResponseEntity<SignupResponse> signup(@RequestBody UserRegisterRequest request){
		SignupResponse response= service.registerUser(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);	
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody UserLoginRequest request){
		LoginResponse response=service.loginUser(request);
		return ResponseEntity.status(HttpStatus.OK).body(response);	
	}
	
	

}
