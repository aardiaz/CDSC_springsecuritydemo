package com.cdsc.spirngmvcdemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cdsc.spirngmvcdemo.model.User;
import com.cdsc.spirngmvcdemo.repository.UserRepository;

@Service
public class UserService implements UserDetailsService {
	
	@Autowired
	private UserRepository userRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		System.out.println("------- user login--------------"+username);
		 
		User dbUser = userRepo.findByUsername(username);
		
		if (dbUser == null) {
			throw new UsernameNotFoundException("User not found with username: " + username);
		}
		
		System.out.println("------- User details --------------"+dbUser.getRole());
		
		org.springframework.security.core.userdetails.User springUser = new org.springframework.security.core.userdetails.User(
											dbUser.getUsername(), 
											dbUser.getPassword(), 
											List.of(new SimpleGrantedAuthority("ROLE_"+dbUser.getRole())) );
		
		System.out.println("------- user login--------------"+springUser);
		
		return springUser;
	}
	
	public  void addUser(User user) {
		userRepo.save(user);
	}

}
