package com.ashu.spring.security.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ashu.spring.security.entity.Roles;
import com.ashu.spring.security.entity.User;
import com.ashu.spring.security.globalException.ValidationFailedException;
import com.ashu.spring.security.jwtService.JwtService;
import com.ashu.spring.security.requestDTO.UserLoginRequest;
import com.ashu.spring.security.requestDTO.UserRegisterRequest;
import com.ashu.spring.security.responseDTO.LoginResponse;
import com.ashu.spring.security.responseDTO.SignupResponse;
import com.ashu.spring.security.userDAO.UserDaoImpl;
import com.ashu.spring.security.validation.EmailValidation;
import com.ashu.spring.security.validation.FirstNameValidation;
import com.ashu.spring.security.validation.LastnameValidation;
import com.ashu.spring.security.validation.PasswordValidation;
import com.ashu.spring.security.validation.RoleValidation;

@Service
public class AuthenticationService {

	@Autowired
	UserDaoImpl dao;
	@Autowired
	PasswordEncoder encodePwd;
	@Autowired
	AuthenticationManager authenticationManager;
	@Autowired
	JwtService jwtService;

	public SignupResponse registerUser(UserRegisterRequest req) {
		var user=new User();
		if (!FirstNameValidation.validateFirstname(req.getFirstName())) {
			throw new ValidationFailedException("Invalid firstname");

		}
		if(!LastnameValidation.vlidateLastname(req.getLastName())) {
			throw new ValidationFailedException("Invalid lastname");

		}
		if( !EmailValidation.validateEmail(req.getEmail())) {
			throw new ValidationFailedException("Invalid email format");
		}
		if(!PasswordValidation.validatePassword(req.getPassword())){
			throw new ValidationFailedException("Invalid Password format");
		}
		if( !RoleValidation.validateRole(req.getRole())){

			throw new ValidationFailedException("Invalid Password format");
		}
		String email = req.getEmail().trim().toLowerCase();
		if (dao.findByEmail(email).isPresent()) {
			throw new ValidationFailedException("User with this email already exists,Try another!");
		}
		user=User.builder()
				.firstName(req.getFirstName())
				.lastName(req.getLastName())
				.email(req.getEmail())
				.password(encodePwd.encode( req.getPassword()))
				.role(req.getRole()!=null?req.getRole()
						:Roles.USER)
				.build();
		dao.save(user);

		return new SignupResponse(user.getFirstName(), user.getLastName(), "Registration Successful");
	}


	public LoginResponse loginUser(UserLoginRequest req) {
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						req.getEmail(), 
						req.getPassword()
						)
				);
		var user = dao.findByEmail(req.getEmail())
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));

		if (!encodePwd.matches(req.getPassword(), user.getPassword())) {
			throw new ValidationFailedException("Invalid password");
		}

		Map<String, Object> claims = new HashMap<>();
		claims.put("role", user.getRole());

		var jwtToken=jwtService.generateToken(claims,user);

		return LoginResponse.builder()
				.token(jwtToken)
				.message("login successful")
				.build();	
	}

}
