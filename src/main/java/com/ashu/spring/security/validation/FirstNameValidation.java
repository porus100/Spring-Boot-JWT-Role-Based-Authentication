package com.ashu.spring.security.validation;

import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

import com.ashu.spring.security.globalException.ValidationFailedException;

@Component
public class FirstNameValidation {

    public static boolean validateFirstname(String firstname) {
        if (firstname == null || firstname.isEmpty()) {
            throw new ValidationFailedException("Firstname can't be empty");
        }
        
        String regex = "^[a-zA-Z][a-zA-Z'-]{1,18}[a-zA-Z]$";
        
        if (!Pattern.compile(regex).matcher(firstname).matches()) {
            throw new ValidationFailedException("Firstname can't be invalid format");
        }
        
        return true;
    }
}

