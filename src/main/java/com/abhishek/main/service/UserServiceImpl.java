package com.abhishek.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhishek.main.entity.User;
import com.abhishek.main.repositry.UserRepositry;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepositry userRepo;

	@Override
	public boolean addUser(User user) {
	
		boolean status = false;
		
		try {
			
			userRepo.save(user);
			status = true;
			
		}catch(Exception e) {
			
			e.printStackTrace();
			status = false;
			
		}
		
		return status;
	}

	@Override
	public User userLogin(String email, String password) {
		
		User user = userRepo.findByEmail(email);
		
		if(user != null && user.getPassword().equals(password)) {
			
			return user;
		}
		
		
		return null;
	}

}
