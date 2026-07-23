package com.Tech.BordingSystem.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.Tech.BordingSystem.entity.AssetAllocation;
import com.Tech.BordingSystem.entity.Users;
import com.Tech.BordingSystem.repository.AssetAllocationRepository;
import com.Tech.BordingSystem.repository.UsersRepository;

@Controller
public class EmployeeController {
	
	@Autowired
	UsersRepository usersRepository;
	
	@Autowired
	AssetAllocationRepository assetAllocationRepository;
	
	@GetMapping("/employee/dashboard")
    public String employeeDashboard(Model model,
                                    Principal principal) {

        Users employee = usersRepository
                .findByWorkEmail(principal.getName())
                .orElse(null);

        if (employee == null) {
            return "redirect:/login";
        }

        List<AssetAllocation> allocations =
                assetAllocationRepository.findByEmployee(employee);

        model.addAttribute("employee", employee);
        model.addAttribute("allocations", allocations);

        return "employeedashboard";
    }
}
