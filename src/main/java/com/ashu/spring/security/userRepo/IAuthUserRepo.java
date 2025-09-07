package com.ashu.spring.security.userRepo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashu.spring.security.entity.User;

public interface IAuthUserRepo extends JpaRepository<User, Integer> {
	Optional<User> findByEmail(String email);
//	String deleteAllByEmail(List<String> email);
	String deleteByEmail(String email);

}
