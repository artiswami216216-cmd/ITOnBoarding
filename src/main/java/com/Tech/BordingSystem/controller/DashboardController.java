package com.Tech.BordingSystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
	
	@GetMapping("/admin/dashboard")
	public String adminDashboard(Model model) {
		model.addAttribute("page","home");
	    return "dashboard";
	}
	
}
