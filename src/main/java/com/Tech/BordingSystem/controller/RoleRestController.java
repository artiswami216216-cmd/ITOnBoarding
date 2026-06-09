package com.Tech.BordingSystem.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Tech.BordingSystem.entity.Role;
import com.Tech.BordingSystem.repository.RoleRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/roles")
public class RoleRestController {

	@Autowired
    RoleRepository roleRepository;
	
	 @PostMapping("/save")
	    public ResponseEntity<?> saveRole(
	            @Valid @RequestBody Role role,
	            BindingResult result) {

	        // VALIDATION ERRORS
	        if(result.hasErrors()) {

	            Map<String, String> errors = new HashMap<>();

	            result.getFieldErrors().forEach(error -> {

	                errors.put(
	                        error.getField(),
	                        error.getDefaultMessage()
	                );
	            });

	            return ResponseEntity.badRequest().body(errors);
	        }

	        // DUPLICATE ROLE CHECK
	        if(roleRepository
	                .findByRoleName(role.getRoleName())
	                .isPresent()) {

	            return ResponseEntity.badRequest()
	                    .body("Role already exists");
	        }

	        // SAVE ROLE
	        Role savedRole = roleRepository.save(role);

	        // RESPONSE
	        return ResponseEntity.ok(savedRole);
	    }
	}

