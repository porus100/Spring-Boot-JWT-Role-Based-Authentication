package com.ashu.spring.security.validation;

import java.util.EnumSet;

import org.springframework.stereotype.Component;

import com.ashu.spring.security.entity.Roles;
import com.ashu.spring.security.globalException.ValidationFailedException;

@Component
public class RoleValidation {
	public static boolean validateRole(Roles role) {
		if (role == null) {
			role=Roles.USER;
		}
		if (role == null) {
		    role = Roles.USER;
		}
		if (!EnumSet.allOf(Roles.class).contains(role)) {
		    throw new ValidationFailedException("Invalid role: " + role);
		}
		return true;
	}


}
