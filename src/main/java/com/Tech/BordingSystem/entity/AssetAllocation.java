package com.Tech.BordingSystem.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "asset_allocation")
public class AssetAllocation {

	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 
	    @ManyToOne
	    @JoinColumn(name = "employee_id")
	    private Users employee;

	    @ManyToOne
	    @JoinColumn(name = "asset_id")
	    private Asset asset;

	    private LocalDateTime allocatedDate;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Users getEmployee() {
			return employee;
		}

		public void setEmployee(Users employee) {
			this.employee = employee;
		}

		public Asset getAsset() {
			return asset;
		}

		public void setAsset(Asset asset) {
			this.asset = asset;
		}

		public LocalDateTime getAllocatedDate() {
			return allocatedDate;
		}

		public void setAllocatedDate(LocalDateTime allocatedDate) {
			this.allocatedDate = allocatedDate;
		}
}
