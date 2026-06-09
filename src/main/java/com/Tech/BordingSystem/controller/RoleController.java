package com.Tech.BordingSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Tech.BordingSystem.entity.Role;
import com.Tech.BordingSystem.service.RoleService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/dashboard")
public class RoleController {
	
	@Autowired
	RoleService roleservice;

	
//	role page open + data show
	@GetMapping("/role")
	public String showRolePage(Model model) {
		model.addAttribute("page","role");
		model.addAttribute("role",new Role());
		model.addAttribute("roles",roleservice.getAllRoles());
		return "dashboard";
	}
	
//	Role save
	@PostMapping("/role/save")
	public String saveRole(@Valid @ModelAttribute Role role,BindingResult result,Model model) {
		if(result.hasErrors()) {
			model.addAttribute("page","role");
			model.addAttribute("roles", roleservice.getAllRoles());
			
			return "dashboard";
		}
		String response = roleservice.saveRole(role);
		if(response.equals("Role already exists")) {
			model.addAttribute("errorMessage", response);
			model.addAttribute("page", "role");
			model.addAttribute("roles",roleservice.getAllRoles());
			
			return "dashboard";
		}
		return "redirect:/dashboard/role";  
	}
	
	@GetMapping("/role/edit/{id}")
	public String editRole(@PathVariable Long id, Model model) {

	    Role role = roleservice.getById(id);

	    model.addAttribute("role", role);
	    model.addAttribute("roles", roleservice.getAllRoles());
	    model.addAttribute("page", "role");

	    return "dashboard";
	}
	
	@GetMapping("/role/delete/{id}")
	public String deleteDepartment(@PathVariable Long id) {
		roleservice.deleteUser(id);
    	return "redirect:/dashboard/role";
    }
	
	

}
