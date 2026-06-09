package com.Tech.BordingSystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Tech.BordingSystem.entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {

	 Optional<Role> findByRoleName(String roleName);
	 
	 List<Role> findAllByOrderByIdAsc();
	 
	 boolean existsByRoleName(String roleName);
	
}
