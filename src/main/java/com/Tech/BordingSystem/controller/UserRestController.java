package com.Tech.BordingSystem.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Tech.BordingSystem.entity.Role;
import com.Tech.BordingSystem.entity.Users;
import com.Tech.BordingSystem.repository.RoleRepository;
import com.Tech.BordingSystem.repository.UsersRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class UserRestController {
	
	@Autowired
	UsersRepository userRepository;
	
	@Autowired
	RoleRepository roleRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;

	 @PostMapping("/save")
	    public ResponseEntity<?> saveUser(
	            @Valid @RequestBody Users users,
	            BindingResult result) {

	        // ENTITY VALIDATION ERRORS
	        if(result.hasErrors()) {

	            Map<String,String> errors = new HashMap<>();

	            result.getFieldErrors().forEach(error -> {
	                errors.put(
	                        error.getField(),
	                        error.getDefaultMessage()
	                );
	            });

	            return ResponseEntity.badRequest().body(errors);
	        }

	        // EMAIL VALIDATION
	        if(userRepository.findByWorkEmail(users.getWorkEmail()).isPresent()) {

	            return ResponseEntity.badRequest()
	                    .body("Email already exists");
	        }

	        // PHONE VALIDATION
	        if(userRepository.findByPhoneNo(users.getPhoneNo()).isPresent()) {

	            return ResponseEntity.badRequest()
	                    .body("Phone number already exists");
	        }

	        // ROLE FETCH
	        Role role = roleRepository
	                .findById(users.getRole().getId())
	                .orElse(null);

	        // ROLE NOT FOUND
	        if(role == null) {

	            return ResponseEntity.badRequest()
	                    .body("Role not found");
	        }

	        String roleName = role.getRoleName();

	        // ONLY EMPLOYEE CAN BE MULTIPLE
	        if(!roleName.equals("ROLE_EMPLOYEE")) {

	            List<Users> existingRole =
	                    userRepository.findByRole_RoleName(roleName);

	            if(!existingRole.isEmpty()) {

	                return ResponseEntity.badRequest()
	                        .body(roleName + " already exists");
	            }
	        }

	        // SET ROLE
	        users.setRole(role);

	        // PASSWORD ENCRYPT
	        users.setPassword(
	                passwordEncoder.encode(users.getPassword())
	        );

	        // DEFAULT VALUES
	        users.setCreatedBy("ADMIN");
	        users.setCreationDate(LocalDateTime.now());

	        // SAVE USER
	        userRepository.save(users);

	        return ResponseEntity.ok("User Saved Successfully");
	    }
	}