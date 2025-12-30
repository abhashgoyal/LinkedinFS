package com.infy.userms.api;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infy.userms.dto.ApiResponse;
import com.infy.userms.dto.LoginDTO;
import com.infy.userms.dto.ProfileUpdateDTO;
import com.infy.userms.dto.UserProfileDTO;
import com.infy.userms.dto.UserRegistrationDTO;
import com.infy.userms.service.UserService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@Validated
@RequestMapping(value = "/users")
@Slf4j
@Tag(name = "User Management", description = "APIs for user registration, login, and profile management")
public class UserAPI{

	 @Autowired
	 private UserService userService;

	   @PostMapping("/register")
	   @Operation(summary = "Register a new user")
	   public ResponseEntity<ApiResponse<UserProfileDTO>> register(
	           @Valid @RequestBody UserRegistrationDTO registrationDTO) {
	       log.info("Registration request received for email: {}", registrationDTO.getEmail());
	       return ResponseEntity.status(HttpStatus.CREATED)
	               .body(userService.register(registrationDTO));
	   }

	   @PostMapping("/login")
	   @Operation(summary = "User login")
	   @CircuitBreaker(name = "loginCircuitBreaker", fallbackMethod = "loginFallback")
	   public ResponseEntity<ApiResponse<UserProfileDTO>> login(
	           @Valid @RequestBody LoginDTO loginDTO) {
	       log.info("Login request received for email: {}", loginDTO.getEmail());
	       return ResponseEntity.ok(userService.login(loginDTO));
	   }
	   
	   public ResponseEntity<ApiResponse<UserProfileDTO>> loginFallback(
	           @Valid @RequestBody LoginDTO loginDTO) {
	       log.info("Login request received for email, Fallback triggered: {}", loginDTO.getEmail());
	       return ResponseEntity.ok(ApiResponse.error("Service temporarily unavailable. Please try again later."));
	   }
	   

	   
	   @GetMapping("/profile/{userId}")
	   @Operation(summary = "Get user profile")
	   public ResponseEntity<ApiResponse<UserProfileDTO>> getProfile(@PathVariable Long userId) {
	       return ResponseEntity.ok(userService.getProfile(userId));
	   }

	   @PutMapping("/profile/{userId}")
	   @Operation(summary = "Update user profile")
	   public ResponseEntity<ApiResponse<UserProfileDTO>> updateProfile(
	           @PathVariable Long userId,
	           @Valid @RequestBody ProfileUpdateDTO updateDTO) {
	       return ResponseEntity.ok(userService.updateProfile(userId, updateDTO));
	   }

	   @GetMapping
	   @Operation(summary = "Get all users")
	   public ResponseEntity<ApiResponse<java.util.List<UserProfileDTO>>> getAllUsers() {
	       return ResponseEntity.ok(userService.getAllUsers());
	   }
	   
	   @GetMapping("/search")
	   @Operation(summary = "Search users by keyword")
	   public ResponseEntity<ApiResponse<java.util.List<UserProfileDTO>>> searchUsers(
	           @RequestParam String keyword) {
	       log.info("Search request received with keyword: {}", keyword);
	       return ResponseEntity.ok(userService.searchUsers(keyword));
	   }
	}