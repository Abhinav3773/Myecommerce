package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import com.app.PiyushClothCollection.entity.Order;
import com.app.PiyushClothCollection.repository.OrderRepository;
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
	@Autowired
	 	private OrderRepository orderRepository;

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
			if(user.getStatus().equals("INACTIVE")) {
				throw new IOException("User is inactive. Cannot send OTP.");
			}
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
	    public Map<Map<String,String>, Map<String,String>> getAllUsers() throws IOException{
	        List<User> users = userRepository.findAll();
			Map<Map<String,String>, Map<String,String>> result = new HashMap<>();

			users.forEach(user -> {
				Map<String,String> userMap = new HashMap<>();
				userMap.put("userId",user.getUserId());
				userMap.put("name",user.getName());
				userMap.put("createdAt",user.getCreatedAt());
				userMap.put("email",user.getEmail());
				userMap.put("phone",user.getPhone());
				userMap.put("role",user.getRole());
				userMap.put("status", user.getStatus());


				AtomicInteger totalOrders = new AtomicInteger();
				AtomicInteger totalRefunded = new AtomicInteger();
				AtomicInteger totalSales = new AtomicInteger();
				AtomicReference<String> lastPurchaseDate = new AtomicReference<>();
				SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);

				List<Order> userOrders = orderRepository.findByUserId(user.getUserId());
				totalOrders.set(userOrders.size());
				System.out.println("SIZE : " + userOrders.size());

				userOrders.forEach(userOrder -> {
					Map<String,String> userOrderStats = new HashMap<>();
					String orderDateStr = userOrder.getCreatedAt();
					System.out.println("STATUS : " + userOrder.getStatus());
					if(userOrder.getStatus().equals("REFUNDED")) {
						totalRefunded.set(totalRefunded.get() + 1);
					}
					else{
						totalSales.set(totalSales.get() + userOrder.getTotalAmount().intValue());
						try {
							Date orderDate = sdf.parse(orderDateStr);
							Date lastDate = lastPurchaseDate.get() == null ? null : sdf.parse(lastPurchaseDate.get());
							if (lastDate == null || orderDate.after(lastDate)) {
								lastPurchaseDate.set(orderDateStr);
							}
						} catch (ParseException e) {
							e.printStackTrace();
						}
					}
					userOrderStats.put("totalOrders",totalOrders.toString());
					userOrderStats.put("totalRefunded",totalRefunded.toString());
					userOrderStats.put("totalSales",totalSales.toString());
					userOrderStats.put("lastPurchaseDate",lastPurchaseDate.toString());
					result.put(userMap, userOrderStats);
					System.out.println(" STATS : " + userOrderStats);
				});
				System.out.println("RESULT : " + result);
			});
			return result;
	    }

	@Override
	public User updateUserStatus(String id, String status) throws IOException {
		User existing = userRepository.findById(id).orElseThrow(() -> new IOException("User Not Found..."));
		existing.setStatus(status);
		return userRepository.save(existing);
	}

}
