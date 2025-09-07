package com.ashu.spring.security.validation;

import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.ashu.spring.security.globalException.ValidationFailedException;

/*
 * PasswordValidation

Requires at least:

1 upper case letter

1 lower case letter

1 digit

1 special character (@$!%*?&)

Minimum length of 8 characters. 
 * */


@Component
public class PasswordValidation {
	public static boolean validatePassword(String password) {
		if (password == null || password.isEmpty()) {
		    throw new ValidationFailedException("Password can't be empty");
		}
		String regex="^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
		return Pattern.compile(regex).matcher(password).matches();
	}

}
