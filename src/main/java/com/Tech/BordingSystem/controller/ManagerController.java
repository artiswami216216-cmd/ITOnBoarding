package com.Tech.BordingSystem.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.Tech.BordingSystem.entity.Users;
import com.Tech.BordingSystem.repository.UsersRepository;

@Controller
public class ManagerController {
	
	@Autowired 
	UsersRepository usersRepository;

	@GetMapping("/manager/dashboard")
	public String managerDashboard(Model model) {
		model.addAttribute("page", "home");
		return "managerdashboard";
		}
	
	@GetMapping("/manager/profile")
	public String managerProfile(Model model,Principal principal) {
	    Users manager = usersRepository
	            .findByWorkEmail(principal.getName())
	            .orElse(null);

	    model.addAttribute("manager", manager);
	    model.addAttribute("page", "profile");

	    return "managerdashboard";
	}
	
	@GetMapping("/manager/onboarding-request")
	public String onboardingRequests(Model model, Principal principal) {
		 Users manager = usersRepository
		            .findByWorkEmail(principal.getName())
		            .orElse(null);

		    List<Users> employees =
		            usersRepository.findByOnboardingStatus("PENDING");

		    model.addAttribute("manager", manager);
		    model.addAttribute("employees", employees);
		    model.addAttribute("page", "requests");

		    return "managerdashboard";
	}
	
	@GetMapping("/manager/approve/{id}")
	public String approve(@PathVariable Long id) {
	    Users employee = usersRepository
	            .findById(id)
	            .orElse(null);

	    if(employee != null) {
	        employee.setOnboardingStatus("APPROVED");
	        usersRepository.save(employee);
	    }
	    return "redirect:/manager/onboarding-request";
	}
	
	@GetMapping("/manager/reject/{id}")
	public String reject(@PathVariable Long id) {
	    Users employee = usersRepository
	            .findById(id)
	            .orElse(null);

	    if(employee != null) {
	        employee.setOnboardingStatus("REJECTED");
	        usersRepository.save(employee);
	    }
	    return "redirect:/manager/onboarding-request";
	}
	
}
