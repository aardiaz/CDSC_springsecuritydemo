package com.cdsc.spirngmvcdemo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.cdsc.spirngmvcdemo.service.UserService;

@Configuration
//@EnableMethodSecurity
//@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private UserService  userService;
	
	
	///1. Authentication: Who are you?(user details configuration)
	
//	@Bean
//	public UserDetailsService  userConfig() {
//		
//		   UserDetails  user1 = User.builder()
//				                    .username("ram")
//				                    .password(passwordEncoder().encode("1234"))
//				                    .roles("USER")
//				                    .build();
//		   
//			UserDetails user2 = User.builder()
//									.username("admin")
//									.password(passwordEncoder().encode("234"))
//									.roles("ADMIN")
//									.build();
//			
//			UserDetails user3 = User.builder()
//					.username("pp")
//					.password(passwordEncoder().encode("p123"))
//					.roles("STUDENT")
//					.build();
//			
//			UserDetails user4 = User.builder()
//					.username("tt")
//					.password(passwordEncoder().encode("tt"))
//					.roles("TEACHER")
//					.build();
//		
//		return new InMemoryUserDetailsManager(user1,user2,user3,user4);
//	}
	
	@Bean
	 public AuthenticationManager  configUser() {
		 
		 DaoAuthenticationProvider  authProvider = new DaoAuthenticationProvider(userService);	
		                      authProvider.setPasswordEncoder(passwordEncoder());
		 
		 return new ProviderManager(authProvider);
	 }
	
	
	//2. Authorization: What can you do?(access control configuration)[define roles]
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		http.csrf(cs->cs.disable())
		     .authorizeHttpRequests(r -> r
				              .requestMatchers("/","/signup").permitAll()
				              .requestMatchers("/customer").hasRole("USER")
				              .requestMatchers("/admin").hasRole("ADMIN")
				              .requestMatchers("/students/**").hasAnyRole("STUDENT","ADMIN")
				              .requestMatchers( HttpMethod.GET, "/students/list").hasRole("TEACHER")
				              .requestMatchers("/teachers/**").hasRole("TEACHER")
				              
				              .anyRequest().authenticated()
				)
		
		       .httpBasic(Customizer.withDefaults());
//		         .formLogin(lf -> lf
//		        		 .loginPage("/userlogin")
//		        		 .loginProcessingUrl("/doloing")
//		        		 .defaultSuccessUrl("/setup")
//		        		 );
		        
			   //.logout(Customizer.withDefaults());

		return http.build();
	}

	//3. Password encoding: How to store password securely?(password encoder configuration)
	@Bean 
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
}
