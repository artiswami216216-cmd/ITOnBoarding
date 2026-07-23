package com.Tech.BordingSystem.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import com.Tech.BordingSystem.entity.Role;
import com.Tech.BordingSystem.entity.Users;
import com.Tech.BordingSystem.repository.RoleRepository;
import com.Tech.BordingSystem.repository.UsersRepository;

@Service
public class UsersService {
	
	@Autowired
	UsersRepository userRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	RoleRepository roleRepository;

	  
	public String saveUser(Users users) {
		Users emailUser = userRepository.findByWorkEmail(users.getWorkEmail()).orElse(null);

	    if(emailUser != null &&
	    	  (users.getId() == null ||!emailUser.getId().equals(users.getId()))) {
	    		    return "Email already Exists";
	    		}
	    
	    Users phoneUser = userRepository.findByPhoneNo(users.getPhoneNo()).orElse(null);

	    if (phoneUser != null &&
	    	    (users.getId() == null ||!phoneUser.getId().equals(users.getId()))) {
	    	    return "Phone Number already Exists";
	    	}
	    if(users.getId() == null) {

	        // New User
	        users.setPassword(passwordEncoder.encode(users.getPassword()));

	    }
	    else {

	        Users existingUser = userRepository.findById(users.getId())
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        // Agar naya password diya hai
	        if(users.getPassword() != null &&
	           !users.getPassword().trim().isEmpty()) {

	            users.setPassword(passwordEncoder.encode(users.getPassword()));

	        }
	        else {

	            // Password field blank hai to purana password rakho
	            users.setPassword(existingUser.getPassword());
	        }
	    }

	 // role validation
	    if(users.getRole() == null || users.getRole().getId() == null) {
	        return "Please Select Role";
	    }

	    Role role = roleRepository.findById(users.getRole().getId()).orElse(null);

	    if(role == null) {
	        return "Invalid Role";
	    }

	    users.setRole(role);
	    String roleName = role.getRoleName();
	    if(!roleName.equalsIgnoreCase("ROLE_EMPLOYEE")) {
	    	
	        List<Users>existingUsers = userRepository.findByRole_RoleName(roleName);

	        if(users.getId()== null && !existingUsers.isEmpty()) {
	            return roleName + " Role already assigned";
	        }
	        if(users.getId()!=null) {
	        	
	         boolean sameUser = existingUsers.stream().anyMatch(u ->
	         users.getId().equals(users.getId()));
	         
	         if(!sameUser && !existingUsers.isEmpty()) {
	            return roleName + " Role already assigned";
	        }
	    }
	    }
	    users.setCreatedBy("Admin");
		users.setCreationDate(LocalDateTime.now());

	    userRepository.save(users);
	    return "User Saved Successfully";
	}
    
	
	public Users register(Users users) {
	    boolean adminExists =userRepository.existsByRoleRoleName("ROLE_ADMIN");

	    if(adminExists) {
	        throw new RuntimeException("Admin already registered");
	    }

	    users.setPassword(passwordEncoder.encode(users.getPassword()));
	    Role role = roleRepository.findByRoleName("ROLE_ADMIN")
	            .orElseThrow(() -> new RuntimeException("Role not found"));
	    users.setRole(role);

	    return userRepository.save(users);
	}

    public List<Users> getAllUsers() {
        return userRepository.findAllByOrderByIdAsc();
    }

	public Users getById(Long id) {
		return userRepository.findById(id).orElse(null);
	}

	public Users saveUserDetails(Users user) {
		return userRepository.save(user);
	}


	public void deleteUser(Long id) {
		userRepository.deleteById(id);
		
	}
}





    