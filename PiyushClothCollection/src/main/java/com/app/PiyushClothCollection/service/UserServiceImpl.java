package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.PiyushClothCollection.dto.UserDTO;
import com.app.PiyushClothCollection.entity.User;
import com.app.PiyushClothCollection.repository.UserRepository;

@Service
@Transactional
public class UserServiceImpl implements UserService{
	
	 @Autowired
	    private UserRepository userRepository;

	    @Override
	    public boolean existsByPhone(String phone) throws IOException{
	        return userRepository.findByPhone(phone).isPresent();
	    }

	    @Override
	    public User saveUser(UserDTO userDTO) throws IOException{
	    	User user = new User();
	    	user = UserDTO.toEntity(userDTO);
	        return userRepository.save(user);
	    }

	    @Override
	    public boolean sendOtp(String phone) throws IOException{
	        Optional<User> userOpt = userRepository.findByPhone(phone);
	        if (userOpt.isEmpty()) {
	            return false;
	        }
	        User user = userOpt.get();
	        String otp = String.valueOf(100000 + new Random().nextInt(900000)); // 6-digit OTP
	        user.setOtp(otp);
	        userRepository.save(user);
	        // In real application, send OTP via SMS gateway here
	        System.out.println("OTP for " + phone + ": " + otp); // For testing/demo
	        return true;
	    }

	    @Override
	    public User verifyOtp(String phone, String otp) throws IOException{
	        Optional<User> userOpt = userRepository.findByPhone(phone);
	        if (userOpt.isEmpty()) {
	            return null;
	        }
	        User user = userOpt.get();
	        if (user.getOtp() != null && user.getOtp().equals(otp)) {
	            user.setOtp(null); // Clear OTP after successful verification
	            userRepository.save(user);
	            return user;
	        }
	        return null;
	    }

	    @Override
	    public User getUserByPhone(String phone) throws IOException{
	        return userRepository.findByPhone(phone).orElse(null);
	    }

	    @Override
	    public User getUserById(String id) throws IOException{
	        return userRepository.findById(id).orElse(null);
	    }

	    @Override
	    public User updateUser(String id, UserDTO userDTO) throws IOException{
	        User existing = userRepository.findById(id).orElseThrow(() -> new IOException("User Not Found..."));
	        existing.setName(userDTO.getName());
	        existing.setEmail(userDTO.getEmail());
	        existing.setPhone(userDTO.getPhone());
	        existing.setRole(userDTO.getRole());
	        // Do not update createdAt or OTP here
	        return userRepository.save(existing);
	    }

	    @Override
	    public boolean deleteUser(String id) throws IOException{
	        Optional<User> existingOpt = userRepository.findById(id);
	        if (existingOpt.isEmpty()) {
	            return false;
	        }
	        userRepository.delete(existingOpt.get());
	        return true;
	    }

	    @Override
	    public List<User> getAllUsers() throws IOException{
	        return userRepository.findAll();
	    }

}
