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

import com.Tech.BordingSystem.entity.Department;
import com.Tech.BordingSystem.service.DepartmentService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/dashboard")
public class DepartmentController {
	
	@Autowired
	DepartmentService departmentService;
	
	@GetMapping("/department")
	public String showDepartmentPage(Model model) {
		model.addAttribute("page","department");
		model.addAttribute("department",new Department());
		model.addAttribute("departments",departmentService.getAllDepartments());
		return "dashboard";
	
	}
	
	@PostMapping("/department/save")
	public String saveDepartment(@Valid @ModelAttribute("department") Department dept, BindingResult result,Model model) {
		
		 if(result.hasErrors()) {

		        model.addAttribute("page", "department");
		        model.addAttribute("department", dept);
		        model.addAttribute("departments",
		                departmentService.getAllDepartments());

		        return "dashboard";
		    }
		 String response = departmentService.saveDepartment(dept);

		    if(response.equals("Department already exists")) {

		        model.addAttribute("errorMessage", response);
		        model.addAttribute("page", "department");
		        model.addAttribute("department", dept);
		        model.addAttribute("departments",
		                departmentService.getAllDepartments());

		        return "dashboard";
		    }
		return "redirect:/dashboard/department";
	}
	
	@GetMapping("/department/edit/{id}")
	public String editDepartment(@PathVariable Long id,Model model) {
		Department dept=departmentService.getById(id);
		
		model.addAttribute("department",dept);
		model.addAttribute("departments",departmentService.getAllDepartments());
		model.addAttribute("page","department");
		
		return "dashboard";
		
	}
	
	@GetMapping("/department/delete/{id}")
	public String deleteDepartment(@PathVariable Long id) {
		departmentService.deleteUser(id);
    	return "redirect:/dashboard/department";
    }

}


















