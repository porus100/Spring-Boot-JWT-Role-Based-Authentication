package com.ashu.spring.security.userDAO;

import java.util.Optional;

import com.ashu.spring.security.entity.User;


public interface IUserDAO {
	Optional<User> findByEmail(String email);
	String deleteByEmail(String email);
//	String deleteAllByEmail(List<String> email);
	User save(User user);
	
}
