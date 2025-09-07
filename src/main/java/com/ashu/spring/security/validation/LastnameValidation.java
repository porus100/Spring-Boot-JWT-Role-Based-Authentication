package com.ashu.spring.security.validation;

import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.ashu.spring.security.globalException.ValidationFailedException;

@Component
public class LastnameValidation {
	public static boolean vlidateLastname(String lastname) {
		 if (lastname == null || lastname.isEmpty()) {
	            throw new ValidationFailedException("Lastname can't be empty");
	        }
	        String regex = "^[a-zA-Z][a-zA-Z'-]{1,18}[a-zA-Z]$";
	        if (!Pattern.compile(regex).matcher(lastname).matches()) {
	            throw new ValidationFailedException("Lastname can't be invalid format");
	        }
	        return true;
	}
}
