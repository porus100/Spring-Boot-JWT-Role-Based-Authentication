package com.ashu.spring.security.globalException;

@SuppressWarnings("serial")
public class UserNotFoundException extends RuntimeException {

	public UserNotFoundException(String message) {
		super(message);
	}
	public UserNotFoundException (String message, Throwable cause) {
		super(message, cause);
	}

	public UserNotFoundException (Throwable cause) {
		super(cause);
	}

}
