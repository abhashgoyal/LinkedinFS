package com.infy.recruitmentms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infy.recruitmentms.dto.ApiResponse;
import com.infy.recruitmentms.dto.JobApplicationDTO;
import com.infy.recruitmentms.enums.ApplicationStatus;
import com.infy.recruitmentms.service.JobApplicationService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/applications")
@Tag(name = "Job Application Management", description = "APIs for job applications")
public class JobApplicationController {

	@Autowired
	private JobApplicationService jobApplicationService;

	// ---------------- APPLY FOR JOB ----------------

	@PostMapping
	@CircuitBreaker(name = "jobControllerCB", fallbackMethod = "applyFallback")
	@Operation(summary = "Apply for a job")
	public ResponseEntity<ApiResponse<JobApplicationDTO>> applyForJob(@Valid @RequestBody JobApplicationDTO dto) {

		return ResponseEntity.ok(jobApplicationService.applyForJob(dto));
	}

	// ---------------- GET USER APPLICATIONS ----------------
	@GetMapping("/user/{userId}")
	@Operation(summary = "Get applications of a user")
	public ResponseEntity<ApiResponse<List<JobApplicationDTO>>> getUserApplications(@PathVariable Long userId) {

		return ResponseEntity.ok(jobApplicationService.getUserApplication(userId));
	}

	// ---------------- GET APPLICATION BY ID ----------------
	@GetMapping("/{applicationId}")
	@Operation(summary = "Get application by ID")
	public ResponseEntity<ApiResponse<JobApplicationDTO>> getApplication(@PathVariable Long applicationId) {

		return ResponseEntity.ok(jobApplicationService.getApplication(applicationId));
	}

	// ---------------- UPDATE APPLICATION STATUS ----------------
	@PutMapping("/{applicationId}/status")
	@CircuitBreaker(name = "jobControllerCB", fallbackMethod = "statusFallback")
	@Operation(summary = "Update application status")
	public ResponseEntity<ApiResponse<JobApplicationDTO>> updateApplicationStatus(@PathVariable Long applicationId,
			@RequestParam ApplicationStatus status) {

		return ResponseEntity.ok(jobApplicationService.updateApplicationStatus(applicationId, status));
	}

	// ---------------- WITHDRAW APPLICATION ----------------
	@PutMapping("/{applicationId}/withdraw")
	@Operation(summary = "Withdraw job application")
	public ResponseEntity<ApiResponse<Void>> withdrawApplication(@PathVariable Long applicationId,
			@RequestParam Long userId) {

		return ResponseEntity.ok(jobApplicationService.withdrawApplication(applicationId, userId));
	}

	// ---------------------FallBack Methods

	public ResponseEntity<ApiResponse<Object>> applyFallback(JobApplicationDTO dto, Throwable thr) {
		return ResponseEntity.ok(ApiResponse.error("Job Application service is temporarily unavailble"));
	}

	public ResponseEntity<ApiResponse<Object>> statusFallback(Long id, ApplicationStatus status,
			Throwable thr) {
		return ResponseEntity.ok(ApiResponse.error("Unable to update application status right now"));
	}
}
