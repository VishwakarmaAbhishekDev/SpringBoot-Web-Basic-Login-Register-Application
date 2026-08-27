package com.abhishek.main.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhishek.main.entity.User;
import java.util.List;


public interface UserRepositry extends  JpaRepository<User, Integer>{

	
	User findByEmail(String email);
	
}
