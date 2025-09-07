package com.ashu.spring.security.responseDTO;

public class SignupResponse {
	private String firstName;
	
	private String lastName;
	private String message;
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public SignupResponse(String firstName, String lastName, String message) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.message = message;
	}
	

}
