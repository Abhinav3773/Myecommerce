package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.app.PiyushClothCollection.dto.UserDTO;
import com.app.PiyushClothCollection.entity.User;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

public interface UserService {

	public boolean existsByPhone(String phone) throws IOException;
	
	public User saveUser(UserDTO userDTO) throws IOException;
	
	 public boolean sendOtp(String phone) throws IOException;
	 
	 public User verifyOtp(String phone, String otp) throws IOException;
	 
	 public User getUserByPhone(String phone) throws IOException;
	 
	 public User getUserById(String id) throws IOException;
	 
	 public User updateUser(String id, UserDTO userDTO) throws IOException;
	 
	 public boolean deleteUser(String id) throws IOException;
	 
	 public Map<Map<String,String>, Map<String,String>> getAllUsers() throws IOException;

	 public User updateUserStatus(String id, String status) throws IOException;
}
