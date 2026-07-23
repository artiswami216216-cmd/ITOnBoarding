package com.Tech.BordingSystem.controller;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.Tech.BordingSystem.entity.Users;
import com.Tech.BordingSystem.repository.UsersRepository;

@Controller
public class HrController {
	
	@Autowired
	UsersRepository usersRepository;
	
	@GetMapping("/hr/profile")
    public String hrprofile(Model model,Principal principal) {
		Users hr =usersRepository.findByWorkEmail(principal.getName()).orElse(null);
		model.addAttribute("hr",hr);    
		model.addAttribute("page","profile");
        return "hrdashboard";
    }
	
	@GetMapping("/hr/employees")
	public String viewEmployee(Model model, Principal principal) {
		Users hr=usersRepository.findByWorkEmail(principal.getName()).orElse(null);
		List<Users> employee =usersRepository.findByRole_RoleNameOrderByIdAsc("ROLE_EMPLOYEE");
		model.addAttribute("hr",hr);
		model.addAttribute("employees",employee);
		model.addAttribute("page","employees");
		return "hrdashboard";
	}
	
	@GetMapping("/hr/employees/edit/{id}")
	public String editEmployee(@PathVariable Long id,
	                           Model model,
	                           Principal principal) {

	    Users hr = usersRepository
	            .findByWorkEmail(principal.getName())
	            .orElse(null);

	    Users employee = usersRepository
	            .findById(id)
	            .orElse(null);

	    // NEW CODE START
	    if (employee != null &&
	    	    employee.getJoiningDate() != null &&
	    	    !"REJECTED".equals(employee.getOnboardingStatus())) {

	    	    List<Users> employees = usersRepository
	    	            .findByRole_RoleNameOrderByIdAsc("ROLE_EMPLOYEE");

	    	    model.addAttribute("hr", hr);
	    	    model.addAttribute("employees", employees);
	    	    model.addAttribute("page", "employees");

	    	    model.addAttribute("errorMessage",
	    	            "Onboarding already completed for this employee.");

	    	    return "hrdashboard";
	    	}
	    // NEW CODE END

	    model.addAttribute("hr", hr);
	    model.addAttribute("employee", employee);
	    model.addAttribute("page", "editEmployee");

	    return "hrdashboard";
	}
	
//	@GetMapping("/hr/employees/edit/{id}")
//	public String editEmployee(@PathVariable Long id,
//	                           Model model,
//	                           Principal principal) {
//
//	    Users hr = usersRepository
//	            .findByWorkEmail(principal.getName())
//	            .orElse(null);
//
//	    Users employee = usersRepository
//	            .findById(id)
//	            .orElse(null);
//
//	    model.addAttribute("hr", hr);
//	    model.addAttribute("employee", employee);
//
//	    model.addAttribute("page", "editEmployee");
//
//	    return "hrdashboard";
//	}
	
	@PostMapping("hr/employees/update")
	public String updateEmployee(@ModelAttribute("employee")Users employee,
			Principal principal, Model model) {
		
		Users existing = usersRepository
				.findById(employee.getId())
				.orElse(null);
		
		if(existing.getJoiningDate() != null &&
				   !"REJECTED".equals(existing.getOnboardingStatus())) {
			
			Users hr = usersRepository
					.findByWorkEmail(principal.getName())
					.orElse(null);
			
			List<Users>employees = usersRepository
					.findByRole_RoleNameOrderByIdAsc("ROLE_EMPLOYEE");
			
			model.addAttribute("hr",hr);
			model.addAttribute("employees",employees);
			model.addAttribute("page","employees");
			model.addAttribute("errorMessage","Onboarding already completed for this employee");
			
			return "hrdashboard";
		}
		
		if(existing !=null) {
			
			existing.setFirstName(employee.getFirstName());
			existing.setLastName(employee.getLastName());
			existing.setPhoneNo(employee.getPhoneNo());
			existing.setDesignation(employee.getDesignation());
			existing.setLocation(employee.getLocation());
			existing.setJoiningDate(employee.getJoiningDate());

			existing.setOnboardingStatus("PENDING");

			System.out.println("Before Save: "
			        + existing.getOnboardingStatus());

			existing.setUpdatedBy("HR");
			existing.setUpdatedDate(LocalDateTime.now());

			usersRepository.save(existing);

			System.out.println("After Save: "
			        + existing.getOnboardingStatus());
		}
		return "redirect:/hr/employees";
		
	}
}






















