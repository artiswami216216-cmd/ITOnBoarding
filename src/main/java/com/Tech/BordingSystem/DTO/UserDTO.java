package com.Tech.BordingSystem.DTO;

import java.time.LocalDateTime;

import com.Tech.BordingSystem.entity.Department;
import com.Tech.BordingSystem.entity.Role;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserDTO {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


	@NotBlank(message="First Name is required")
	@Size(min = 2, max = 25,
	message = "First Name must be between 2 and 25 characters")
	private String firstName;

	@NotBlank(message="Last Name is required")
	@Size(min = 2, max = 25,
	message = "Last Name must be between 2 and 25 characters")
	@NotBlank(message="Last Name is required")
	private String lastName;

	@Email(message = "Invalid Email Format")
    @NotBlank(message = "Email is required")
	@Column(unique = true)
	private String workEmail;

	@NotBlank(message = "Phone Number is required")
    @Pattern(regexp = "^[0-9]{10}$",
             message = "Phone Number must be 10 digits")
	@Column(unique = true)
	private String phoneNo;

	@NotBlank(message = "Password is required")
    @Pattern(regexp="^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&]).{8,14}$",
    message="Password must contain alphabet, number & special character (8-14 chars)")
    @Size(min = 6, message = "Password must be at least 6 characters")
	private String password;

	@NotNull(message = "Role is required")
	@ManyToOne
	@JoinColumn(name="role_id")
	private Role role;
	
	@ManyToOne
	@JoinColumn(name="department_id")
	private Department department;

	 @Column(name = "created_by")
	 private String createdBy;
	 
	 @Column(name = "creation_date")
	 private LocalDateTime creationDate;
	 
	    @PrePersist
	    public void prePersist() {

	        this.createdBy = "Admin";
	        this.creationDate = LocalDateTime.now();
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

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

}
