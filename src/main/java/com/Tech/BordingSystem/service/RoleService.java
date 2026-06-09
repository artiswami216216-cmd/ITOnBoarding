package com.Tech.BordingSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Tech.BordingSystem.entity.Role;
import com.Tech.BordingSystem.repository.RoleRepository;

@Service
public class RoleService {
	
	@Autowired
	RoleRepository roleRepository;
	
	public String saveRole(Role role) {
		role.setRoleName(role.getRoleName().trim().toUpperCase());
		
		Optional<Role> existingRole =
		        roleRepository.findByRoleName(role.getRoleName());

		if(existingRole.isPresent() &&
		   !existingRole.get().getId().equals(role.getId())) {

		    return "Role already exists";
		}
		
		roleRepository.save(role);
		return "saved";
	}
	
	public List<Role>getAllRoles(){
		return roleRepository.findAllByOrderByIdAsc();
	}

	public Role getById(Long id) {
		return roleRepository.findById(id).orElse(null);
	}

	public void deleteUser(Long id) {
		roleRepository.deleteById(id);
		
	}

}
