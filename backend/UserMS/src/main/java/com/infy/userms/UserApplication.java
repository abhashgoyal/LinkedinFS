package com.infy.userms;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.infy.userms.repository.UserRepository;

@SpringBootApplication
public class UserApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserApplication.class, args);
	}
	
	@Autowired
	public UserRepository userRepository;

	
	@Bean
	ModelMapper modelMapper() {
	     return new ModelMapper();
	}

	@Bean
	PasswordEncoder passwordEncoder() {
	     return new BCryptPasswordEncoder();
	}
	  
}
