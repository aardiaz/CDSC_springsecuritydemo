package com.cdsc.spirngmvcdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {

	@GetMapping("/")
	public String index() {

		return "Index page";
	}

	@GetMapping("/customer")
	public String getCustomer() {

		return "Customer page";
	}

	@GetMapping("/admin")
	public String getAdmin() {

		return "Admin page";
	}

	@GetMapping("/home")
	public String getHome() {
		
		return "Home page";
	}
}
