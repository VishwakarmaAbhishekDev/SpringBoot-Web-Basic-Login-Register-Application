package com.abhishek.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.abhishek.main.entity.User;
import com.abhishek.main.service.UserService;



@Controller
public class UserController {
	
	
	@Autowired
	private UserService userSer;
	
	
	@GetMapping("/regPage")
	public String openReg(Model model) {
		
		model.addAttribute("user", new User());
		
		return "register";
		
	}
	
	@PostMapping("/registerPage")
	public String putUser(@ModelAttribute("user") User user, Model model) {
		
		boolean status = userSer.addUser(user);
		
		if(status) {


				model.addAttribute("sucess" , "Register success");
		
			
		}else {
			
			model.addAttribute("faild" , "Register not success");
			
		}
		
		return "register";
		
	}
	
	
	@GetMapping("/logPage")
	public String openLog(Model model) {
		
		model.addAttribute("loginUser",new User());
		
		return "login";
		
	}
	
	@PostMapping("/loginPage")
	public String userLogin(@ModelAttribute("loginUser") User user, Model model) {
		
		User validUser = userSer.userLogin(user.getEmail(),user.getPassword());
		
		if(validUser != null) {
			
			System.out.println("login");
			
		}else {
			
			model.addAttribute("failed" , "not login");
			
		}
		
		return "profile";
		
	}

}
