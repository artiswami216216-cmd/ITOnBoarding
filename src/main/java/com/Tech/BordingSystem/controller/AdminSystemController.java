package com.Tech.BordingSystem.controller;

import java.security.Principal;
import java.time.LocalDateTime;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Tech.BordingSystem.entity.Asset;
import com.Tech.BordingSystem.entity.AssetAllocation;
import com.Tech.BordingSystem.entity.Users;
import com.Tech.BordingSystem.repository.AssetAllocationRepository;
import com.Tech.BordingSystem.repository.AssetRepository;
import com.Tech.BordingSystem.repository.UsersRepository;

@Controller
public class AdminSystemController {
	
	@Autowired
	UsersRepository usersRepository;
	
	@Autowired
	AssetRepository assetRepository;
	
	@Autowired
	AssetAllocationRepository assetAllocationRepository;
	
	@GetMapping("/admin-system/dashboard")
	public String adminDashboard(Model model,Principal principal) {
		Users admin = usersRepository.findByWorkEmail(principal.getName()).orElse(null);
		model.addAttribute("admin", admin);
		model.addAttribute("page", "home");
		
		return "adminsystemdashboard";
	}
	
	@GetMapping("/admin-system/profile")
	public String profile(Model model,Principal principal) {
		Users admin = usersRepository.findByWorkEmail(principal.getName()).orElse(null);
		
		model.addAttribute("admin", admin);
		model.addAttribute("page", "profile");
		
		return "adminsystemdashboard";
	}
	
	@GetMapping("/admin-system/assets")
	public String assetsAllocation(Model model,Principal principal) {
		Users admin= usersRepository.findByWorkEmail(principal.getName()).orElse(null);
		List<Users> employees = usersRepository.findByOnboardingStatusIn(
		        List.of("APPROVED", "COMPLETED"));
		
		model.addAttribute("admin", admin);
		model.addAttribute("employees", employees);
		model.addAttribute("page", "assets");
		
		return "adminsystemdashboard";
	}
	
	@GetMapping("/admin-system/allocate/{id}")
	public String allocateForm(@PathVariable Long id,Model model,Principal principal) {
	    Users admin = usersRepository.findByWorkEmail(principal.getName()).orElse(null);
	    Users employee = usersRepository.findById(id).orElse(null);

	    List<Asset> assets = assetRepository.findAll();
	    List<AssetAllocation> allocatedAssets =
	            assetAllocationRepository.findByEmployee(employee);

	    model.addAttribute("allocatedAssets", allocatedAssets);
	    model.addAttribute("admin", admin);
	    model.addAttribute("employee", employee);
	    model.addAttribute("assets", assets);
	    model.addAttribute("page", "allocateForm");

	    return "adminsystemdashboard";
	}
	
	@PostMapping("/admin-system/allocate")
	public String allocateAsset( @RequestParam Long employeeId, @RequestParam List<Long> assetIds,RedirectAttributes redirectAttributes) {

	    Users employee =usersRepository.findById(employeeId).orElse(null);

	    if (employee != null) {
	        for (Long assetId : assetIds) {
	            Asset asset = assetRepository.findById(assetId).orElse(null);

	            if (asset != null) {
	                AssetAllocation allocation = new AssetAllocation();

	                allocation.setEmployee(employee);
	                allocation.setAsset(asset);
	                allocation.setAllocatedDate(LocalDateTime.now());

	                assetAllocationRepository.save(allocation);
	            }
	        }

	        employee.setOnboardingStatus("COMPLETED");
	        usersRepository.save(employee);

	        redirectAttributes.addFlashAttribute(
	                "successMessage",
	                "🎉 " + employee.getFirstName()
	                + " onboarding completed successfully!");
	    }

	    return "redirect:/admin-system/assets";
	}
	
	

}
