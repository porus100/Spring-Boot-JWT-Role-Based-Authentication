package com.ashu.spring.security.validation;

import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.ashu.spring.security.globalException.ValidationFailedException;

@Component
public class EmailValidation {
	
	public static boolean validateEmail(String email) {
		if (email == null || email.isEmpty()) {
		    throw new ValidationFailedException("Email can't be empty");
		}
		String regex="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
		return Pattern.compile(regex).matcher(email).matches();
		
	}

}
