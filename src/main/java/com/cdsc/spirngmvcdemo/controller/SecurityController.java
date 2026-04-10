package com.cdsc.spirngmvcdemo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {

	@GetMapping("/")
	public String index() {

		return "Index page";
	}

	@PreAuthorize("hasRole('USER') or hasRole('ADMIN')") // Only users with the 'USER' role can access this endpoint)
	@GetMapping("/customer")
	public String getCustomer() {

		return "Customer page";
	}

	@PreAuthorize("hasRole('ADMIN')") // Only users with the 'ADMIN' role can access this endpoint
	@GetMapping("/admin")
	public String getAdmin() {

		return "Admin page";
	}

	@PreAuthorize("hasRole('USER')")
	@GetMapping("/home")
	public String getHome() {
		
		return "Home page";
	}
}
