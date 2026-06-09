package com.Tech.BordingSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.Tech.BordingSystem.DTO.RegisterDTO;
import com.Tech.BordingSystem.DTO.UserDTO;
import com.Tech.BordingSystem.entity.Users;
import com.Tech.BordingSystem.service.DepartmentService;
import com.Tech.BordingSystem.service.RoleService;
import com.Tech.BordingSystem.service.UsersService;

import jakarta.validation.Valid;

@Controller
public class UsersController {
	
	@Autowired
	UsersService usersService;
	
	@Autowired
	RoleService roleService;
	
	@Autowired
	DepartmentService departmentService;
	
	
    // REGISTER PAGE
    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("user", new RegisterDTO());
        return "register";
    }

    //REGISTER SAVE
    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("user") RegisterDTO registerDTO,
            BindingResult result) {

        if(result.hasErrors()) {
            return "register";
        }

        Users users = new Users();

        users.setFirstName(registerDTO.getFirstName());
        users.setLastName(registerDTO.getLastName());
        users.setWorkEmail(registerDTO.getWorkEmail());
        users.setPassword(registerDTO.getPassword());
        users.setPhoneNo(registerDTO.getPhoneNo());
        users.setAddress(registerDTO.getAddress());
        users.setDateOfBirth(registerDTO.getDateOfBirth());
        users.setGender(registerDTO.getGender());
       

        try {
            usersService.register(users);
        } 
        catch (RuntimeException e) {
            result.rejectValue("workEmail",null,e.getMessage());
            return "register";
        }
        return "login";
    }
    // LOGIN
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // DASHBOARD HOME
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("page", "home");
        return "dashboard";
    }

    // USER PAGE
    @GetMapping("/dashboard/user")
    public String userPage(Model model) {

        model.addAttribute("page", "user");

        model.addAttribute("user", new UserDTO()); // form
        model.addAttribute("users", usersService.getAllUsers()); // table
        model.addAttribute("roles", roleService.getAllRoles()); // dropdown
        model.addAttribute("departments", departmentService.getAllDepartments());

        return "dashboard";
    }

    // SAVE USER
    @PostMapping("/dashboard/user/save")
    public String saveUser(@Valid @ModelAttribute("user")UserDTO userDTO,BindingResult result,Model model) {
    	
    	if(result.hasErrors()) {
    		model.addAttribute("page","user");
    		model.addAttribute("roles", roleService.getAllRoles());
    		model.addAttribute("users", usersService.getAllUsers());
    		return "dashboard";
    	}
    	Users users = new Users();
    	
    	users.setId(userDTO.getId());
    	
     	users.setFirstName(userDTO.getFirstName());
        users.setLastName(userDTO.getLastName());
        users.setWorkEmail(userDTO.getWorkEmail());
        users.setPhoneNo(userDTO.getPhoneNo());
        users.setPassword(userDTO.getPassword());
        users.setRole(userDTO.getRole());
        users.setDepartment(userDTO.getDepartment());
        users.setCreatedBy(userDTO.getCreatedBy());
        users.setCreationDate(userDTO.getCreationDate());
        
        
        String message = usersService.saveUser(users);

        if(!message.equals("User Saved Successfully")) {

        	if(message.equals("Email already Exists")) {
        		model.addAttribute("emailError",message);
        	}
        	if(message.equals("Phone Number already Exists")) {
        		model.addAttribute("phoneError",message);
        	}
        	if(message.contains("Role already assigned")) {
        		model.addAttribute("roleError",message);
        		
        	}

            model.addAttribute("page", "user");
            model.addAttribute("roles", roleService.getAllRoles());
            model.addAttribute("users", usersService.getAllUsers());

            return "dashboard";
        }

        return "redirect:/dashboard/user";
    }
    
    //EDIT USER
    @GetMapping("/dashboard/user/edit/{id}")
    public String editUser(@PathVariable Long id,Model model) {
    	Users user=usersService.getById(id);
    	
    	model.addAttribute("user",user);
    	model.addAttribute("roles",roleService.getAllRoles());
    	model.addAttribute("users", usersService.getAllUsers());
    	model.addAttribute("departments", departmentService.getAllDepartments());
    	model.addAttribute("page", "user");
    	
    	 return "dashboard";
    }
    
    @GetMapping("/dashboard/user/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
    	usersService.deleteUser(id);
    	return "redirect:/dashboard/user";
    }
     
    
    
}



















