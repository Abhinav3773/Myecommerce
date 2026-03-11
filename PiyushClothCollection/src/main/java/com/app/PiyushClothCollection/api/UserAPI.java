package com.app.PiyushClothCollection.api;

import com.app.PiyushClothCollection.dto.UserDTO;
import com.app.PiyushClothCollection.entity.User;
import com.app.PiyushClothCollection.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/user")
public class UserAPI {

    @Autowired
    private UserService userService;

    // Register a new user
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserDTO userDTO) throws IOException{
        if (userDTO == null || userDTO.getPhone() == null || userDTO.getPhone().isEmpty()) {
            return ResponseEntity.badRequest().body("Phone number is required.");
        }
        if (userService.existsByPhone(userDTO.getPhone())) {
            return ResponseEntity.badRequest().body("User already exists with this phone number.");
        }
        userDTO.setCreatedAt(Instant.now().toString());
        userDTO.setRole(userDTO.getRole() == null ? "USER" : userDTO.getRole());
        userDTO.setStatus("ACTIVE");
        User saved = userService.saveUser(userDTO);
        return ResponseEntity.ok(saved);
    }

    // Send OTP for login
    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestParam String phone) throws IOException{
        if (phone == null || phone.isEmpty()) {
            return ResponseEntity.badRequest().body("Phone number is required.");
        }
        boolean sent = userService.sendOtp(phone);
        if (!sent) {
            return ResponseEntity.badRequest().body("Failed to send OTP. User may not exist.");
        }
        return ResponseEntity.ok("OTP sent successfully.");
    }

    // Verify OTP and login
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestParam String phone, @RequestParam String otp) throws IOException{
        if (phone == null || phone.isEmpty() || otp == null || otp.isEmpty()) {
            throw new IOException("Phone and OTP are required.");
        }
        User user = userService.verifyOtp(phone, otp);
        if (user == null) {
        	throw new IOException("Invalid OTP or phone number.");
        }
        return ResponseEntity.ok(user);
    }

    // Get user by phone
    @GetMapping("/by-phone")
    public ResponseEntity<?> getUserByPhone(@RequestParam String phone) throws IOException{
        if (phone == null || phone.isEmpty()) {
            return ResponseEntity.badRequest().body("Phone number is required.");
        }
        User user = userService.getUserByPhone(phone);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    // Get user by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable String id) throws IOException{
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    // Update user details
    @PutMapping("/update-user/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @RequestBody UserDTO userDTO) throws IOException{
        User updated = userService.updateUser(id, userDTO);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/update-status/{id}")
    public ResponseEntity<?> updateUserStatus(@PathVariable String id, @RequestParam String status) throws IOException{
        User updated = userService.updateUserStatus(id, status);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }


    // Delete user
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) throws IOException{
        boolean deleted = userService.deleteUser(id);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    // Get all users (admin)
    @GetMapping("/all")
    public ResponseEntity<Map<Map<String,String>, Map<String,String>>> getAllUsers() throws IOException{
        Map<Map<String,String>, Map<String,String>> users = userService.getAllUsers();
        if (users == null || users.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(users);
    }
}