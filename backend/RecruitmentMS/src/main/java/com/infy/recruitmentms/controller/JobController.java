package com.infy.recruitmentms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infy.recruitmentms.dto.ApiResponse;
import com.infy.recruitmentms.dto.JobDTO;
import com.infy.recruitmentms.enums.JobType;
import com.infy.recruitmentms.service.JobService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/jobs")
@Tag(name = "Job Management", description = "APIs for job listings")
public class JobController {

	@Autowired
	private JobService jobService;

	// ---------------- CREATE JOB ----------------
	@PostMapping("/createJob")
	@CircuitBreaker(name = "jobControllerCB", fallbackMethod = "createJobFallback")
	@Operation(summary = "Create a new job")
	public ResponseEntity<ApiResponse<JobDTO>> createJob(@Valid @RequestBody JobDTO jobDTO) {

		return ResponseEntity.ok(jobService.createJob(jobDTO));
	}

	// ---------------- GET JOB BY ID ----------------
	@GetMapping("/{jobId}")
	@CircuitBreaker(name = "jobControllerCB", fallbackMethod = "getJobFallback")
	@Operation(summary = "Get job by ID")
	public ResponseEntity<ApiResponse<JobDTO>> getJob(@PathVariable Long jobId) {

		return ResponseEntity.ok(jobService.getJob(jobId));
	}

	// ---------------- GET ALL ACTIVE JOBS ----------------
	@GetMapping
	@Operation(summary = "Get all active jobs")
	public ResponseEntity<ApiResponse<List<JobDTO>>> getAllJobs() {

		return ResponseEntity.ok(jobService.getAllActiveJobs());
	}

	// ---------------- SEARCH JOBS ----------------
	@GetMapping("/search")
	@Operation(summary = "Search jobs with filters")
	public ResponseEntity<ApiResponse<List<JobDTO>>> searchJobs(@RequestParam(required = false) String category,
			@RequestParam(required = false) String location, @RequestParam(required = false) JobType jobType) {

		return ResponseEntity.ok(jobService.searchJobs(category, location, jobType));
	}

	// --------------- Fallback Method----------

	public ResponseEntity<ApiResponse<Object>> getJobFallback(Long jobId, Throwable thr) {
		return ResponseEntity.ok(ApiResponse
				.error("Service Temporarily unavailable .Lease Try again Later: "));
	}

	public ResponseEntity<ApiResponse<Object>> createJobFallback(JobDTO jobDTO, Throwable thr) {

		return ResponseEntity.ok(ApiResponse
				.error("Service Temporarily unavailable .Lease Try again Later: "));
	}
}