package com.ashu.spring.security.globalException;

@SuppressWarnings("serial")
public class ValidationFailedException extends RuntimeException {

	public ValidationFailedException(String msg) {
		super(msg);
	}
	public ValidationFailedException(String msg, Throwable cause) {
		super(msg,cause);
	}
	public ValidationFailedException (Throwable cause) {
		super(cause);
	}

}
