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

import com.Tech.BordingSystem.entity.Department;
import com.Tech.BordingSystem.repository.DepartmentRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/departments")
public class DepartmentRestController {
	
	@Autowired
	DepartmentRepository departmentRepository;
	
	 @PostMapping("/save")
	    public ResponseEntity<?> saveDepartment(
	            @Valid @RequestBody Department department,
	            BindingResult result) {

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

	        if(departmentRepository
	                .findByDepartmentName(
	                        department.getDepartmentName()
	                ).isPresent()) {

	            return ResponseEntity.badRequest()
	                    .body("Department already exists");
	        }

	        Department savedDepartment =
	                departmentRepository.save(department);
	        return ResponseEntity.ok(savedDepartment);
	    }
	}
	
	
