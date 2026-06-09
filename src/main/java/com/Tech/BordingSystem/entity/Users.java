package com.Tech.BordingSystem.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Users {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	   
	    @Column(name = "first_name")
	    private String firstName;
	    
	    @Column(name = "last_name")
	    private String lastName;
	    
	    @Column(name = "date_of_birth")
	    private LocalDate dateOfBirth;
	    
	    private String gender;

	 
	    @Column(name = "work_email")
	    private String workEmail; 
	   
	    @Column(name = "phone_no")
	    private String phoneNo;
	    
	    private String password;
	    
	    private String address;
	   
	    private String designation;
	    
	    private String location;
	   
	    @ManyToOne
	    @JoinColumn(name="department_id")
	    private Department department;

	    @Column(name = "created_by")
	    private String createdBy;
	    
	    @Column(name = "creation_date")
	    private LocalDateTime creationDate;
	    
	    @Column(name="updated_by")
	    private String updatedBy;
	    
	    @Column(name="updated_date")
	    private LocalDateTime updatedDate;
	    
	    @Column(name="joining_date")

       @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")	
	    private LocalDateTime joiningDate;
	    
	    public LocalDateTime getJoiningDate() {
			return joiningDate;
		}
		public void setJoiningDate(LocalDateTime joiningDate) {
			this.joiningDate = joiningDate;
		}
		@ManyToOne
	    @JoinColumn(name = "role_id")
	    private Role role;
		
		private String onboardingStatus;

	
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getFirstName() {
			return firstName;
		}
		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}
		public String getLastName() {
			return lastName;
		}
		public void setLastName(String lastName) {
			this.lastName = lastName;
		}
		public LocalDate getDateOfBirth() {
			return dateOfBirth;
		}
		public void setDateOfBirth(LocalDate dateOfBirth) {
			this.dateOfBirth = dateOfBirth;
		}
		public String getGender() {
			return gender;
		}
		public void setGender(String gender) {
			this.gender = gender;
		}
		public String getWorkEmail() {
			return workEmail;
		}
		public void setWorkEmail(String workEmail) {
			this.workEmail = workEmail;
		}
		public String getPhoneNo() {
			return phoneNo;
		}
		public void setPhoneNo(String phoneNo) {
			this.phoneNo = phoneNo;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public String getDesignation() {
			return designation;
		}
		public void setDesignation(String designation) {
			this.designation = designation;
		}

		public String getCreatedBy() {
			return createdBy;
		}
		public void setCreatedBy(String createdBy) {
			this.createdBy = createdBy;
		}
		public LocalDateTime getCreationDate() {
			return creationDate;
		}
		public void setCreationDate(LocalDateTime creationDate) {
			this.creationDate = creationDate;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		
		public Role getRole() {
			return role;
		}
		public void setRole(Role role) {
			this.role = role;
		}
		public Department getDepartment() {
			return department;
		}
		public void setDepartment(Department department) {
			this.department = department;
		}
		public String getUpdatedBy() {
			return updatedBy;
		}
		public void setUpdatedBy(String updatedBy) {
			this.updatedBy = updatedBy;
		}
		public LocalDateTime getUpdatedDate() {
			return updatedDate;
		}
		public void setUpdatedDate(LocalDateTime updatedDate) {
			this.updatedDate = updatedDate;
		}
		
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		public String getOnboardingStatus() {
			return onboardingStatus;
		}
		public void setOnboardingStatus(String onboardingStatus) {
			this.onboardingStatus = onboardingStatus;
		}
		
	
	}


