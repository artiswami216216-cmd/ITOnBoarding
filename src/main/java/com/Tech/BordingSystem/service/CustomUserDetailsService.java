package com.Tech.BordingSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import com.Tech.BordingSystem.entity.Users;
import com.Tech.BordingSystem.repository.UsersRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	@Autowired
	UsersRepository userRepository;
	
	@Override 
	public UserDetails loadUserByUsername(String workEmail) {
		
		System.out.println("Trying login with: " + workEmail); //

	    Users users = userRepository.findByWorkEmail(workEmail)
	            .orElseThrow(() -> new UsernameNotFoundException("Users not found"));

	    System.out.println("User Found: " + users.getWorkEmail()); //
	    System.out.println("Role: " + users.getRole().getRoleName());//
	   
	    String roleName =users.getRole().getRoleName();

	    if (roleName == null) {
	        roleName = "ROLE_USER"; 
	    }

	    return org.springframework.security.core.userdetails.User
	            .withUsername(users.getWorkEmail())
	            .password(users.getPassword())
	            .roles(roleName.replace("ROLE_", ""))
	            .build();
	}
	
	

}
