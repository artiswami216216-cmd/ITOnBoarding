package com.Tech.BordingSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Tech.BordingSystem.entity.AssetAllocation;
import com.Tech.BordingSystem.entity.Users;

@Repository
public interface AssetAllocationRepository extends JpaRepository<AssetAllocation, Long> {

	List<AssetAllocation> findByEmployee(Users employee);
}
