package com.infy.recruitmentms.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.infy.recruitmentms.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionalHandler {

	@ExceptionHandler(JobNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleJobNotFound(JobNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error(ex.getMessage()));
	}

	@ExceptionHandler(JobApplicationNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleJobNotFound(JobApplicationNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error(ex.getMessage()));
	}

	@ExceptionHandler(UnauthorizedActionException.class)
	public ResponseEntity<ApiResponse<Object>> handleJobNotFound(UnauthorizedActionException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error(ex.getMessage()));
	}

}
