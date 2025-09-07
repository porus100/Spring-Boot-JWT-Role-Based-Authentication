package com.ashu.spring.security.userDAO;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ashu.spring.security.entity.User;
import com.ashu.spring.security.userRepo.IAuthUserRepo;

@Repository
public class UserDaoImpl implements IUserDAO {
	@Autowired
	IAuthUserRepo userRepo;

	@Override
	public Optional<User> findByEmail(String email) {
		return userRepo.findByEmail(email);
	}

	@Override
	public String deleteByEmail(String email) {
		return deleteByEmail(email);
	}

//	@Override
//	public String deleteAllByEmail(List<String> email) {
//		return userRepo.deleteAllByEmail(email);
//	}

	@Override
	public User save(User user) {
		return userRepo.save(user);
	}
	

}
