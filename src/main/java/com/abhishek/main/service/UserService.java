package com.abhishek.main.service;

import com.abhishek.main.entity.User;

public interface UserService {
	
	public boolean addUser(User user);
	public User userLogin(String email, String password);

}
