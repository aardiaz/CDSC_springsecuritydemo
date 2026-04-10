package com.cdsc.spirngmvcdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cdsc.spirngmvcdemo.model.User;
import com.cdsc.spirngmvcdemo.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private PasswordEncoder passwordencoder;
	
	@PostMapping("/signup")
	public  String userSignup(@RequestBody User user) {
		
		user.setPassword(passwordencoder.encode(user.getPassword()));
		userService.addUser(user);
		
		return "signup success";
	}

}
