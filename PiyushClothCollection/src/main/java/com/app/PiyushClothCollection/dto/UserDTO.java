package com.app.PiyushClothCollection.dto;

import com.app.PiyushClothCollection.entity.User;

public class UserDTO {
	
	private String id;

	private String userId;

    private String name;

    private String email;

    private String phone; 

    private String otp; 

    private String role;

    private String createdAt;

	private String status;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public static UserDTO fromEntity(User user) {
		UserDTO userDTO = new UserDTO();
		userDTO.setCreatedAt(user.getCreatedAt());
		userDTO.setEmail(user.getEmail());
		userDTO.setId(user.getId());
		userDTO.setName(user.getName());
		userDTO.setOtp(user.getOtp());
		userDTO.setPhone(user.getPhone());
		userDTO.setRole(user.getRole());
		userDTO.setUserId(user.getUserId());
		userDTO.setStatus(user.getStatus());
		return userDTO;
	}
	
	public static User toEntity(UserDTO userDTO) {
		User user = new User();
		user.setCreatedAt(userDTO.getCreatedAt());
		user.setEmail(userDTO.getEmail());
		user.setId(null);
		user.setName(userDTO.getName());
		user.setOtp(userDTO.getOtp());
		user.setPhone(userDTO.getPhone());
		user.setRole(userDTO.getRole());
		user.setUserId(userDTO.getUserId());
		user.setStatus(userDTO.getStatus());
		return user;
	}
}
