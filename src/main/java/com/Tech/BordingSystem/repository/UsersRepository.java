package com.Tech.BordingSystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.Tech.BordingSystem.entity.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users,Long>{

	 Optional<Users> findByWorkEmail(String workEmail);
	 
	 List<Users> findAllByOrderByIdAsc();
	 List<Users> findByRole_RoleName(String roleName);
	 
	 boolean existsByRoleRoleName(String roleName);

	 Optional<Users> findByPhoneNo(String phoneNo);
	 List<Users> findByRole_RoleNameOrderByIdAsc(String roleName);
	
	 Optional<Users> findFirstByRole_RoleName(String roleName);
	 List<Users> findByOnboardingStatus(String status);
	 
	 List<Users> findByOnboardingStatusIn(List<String> status);
	 
}