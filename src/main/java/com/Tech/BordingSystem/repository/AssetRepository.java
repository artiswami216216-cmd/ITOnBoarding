package com.Tech.BordingSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Tech.BordingSystem.entity.Asset;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long>{
	
	List<Asset>findByStatus(String status);
}
