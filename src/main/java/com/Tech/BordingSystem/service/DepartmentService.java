package com.Tech.BordingSystem.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Tech.BordingSystem.entity.Department;
import com.Tech.BordingSystem.repository.DepartmentRepository;

@Service
public class DepartmentService {
	
	@Autowired
	DepartmentRepository departmentRepository;
	
	public String saveDepartment(Department dept) {
		
		Optional<Department> existingDepartment =
		        departmentRepository.findByDepartmentName(
		                dept.getDepartmentName());

		if(existingDepartment.isPresent() &&
		   !existingDepartment.get().getId()
		   .equals(dept.getId())) {

		    return "Department already exists";
		}
		dept.setCreatedBy("Admin");
		dept.setCreatedDate(LocalDateTime.now());
		departmentRepository.save(dept);
		
		return "saved";
	}
	
	
	public List<Department>getAllDepartments(){
		return departmentRepository.findAllByOrderByIdAsc();
	}

	public Department getById(Long id) {
		return departmentRepository.findById(id).orElse(null);
	}


	public void deleteUser(Long id) {
		departmentRepository.deleteById(id);
		
	}

}
