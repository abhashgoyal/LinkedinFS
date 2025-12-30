package com.infy.recruitmentms.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.infy.recruitmentms.dto.ApiResponse;
import com.infy.recruitmentms.dto.JobApplicationDTO;
import com.infy.recruitmentms.entity.Job;
import com.infy.recruitmentms.entity.JobApplication;
import com.infy.recruitmentms.enums.ApplicationStatus;
import com.infy.recruitmentms.exception.JobApplicationNotFoundException;
import com.infy.recruitmentms.exception.JobNotFoundException;
import com.infy.recruitmentms.exception.UnauthorizedActionException;
import com.infy.recruitmentms.repository.JobApplicationRepository;
import com.infy.recruitmentms.repository.JobRepository;
import com.infy.recruitmentms.service.JobApplicationService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
public class JobApplicationServiceImpl implements JobApplicationService {

	@Autowired
	private JobRepository jobRepository;
	@Autowired
	private JobApplicationRepository jobApplicationRepository;
	@Autowired
	private ModelMapper modelMapper;
	

	// --------------Apply For Job----------

	@Override
	public ApiResponse<JobApplicationDTO> applyForJob(JobApplicationDTO dto) {

		Job job = jobRepository.findById(dto.getJobId()).orElseThrow(() -> new JobNotFoundException("Job Not Found"));
		if (!job.getIsActive()) {
			throw new RuntimeException("Job is no longer active");
		}

		jobApplicationRepository.findByJobIdAndUserId(dto.getJobId(), dto.getUserId()).ifPresent(app -> {
			throw new RuntimeException("Already applied for this job");
		});
		
		JobApplication application = modelMapper.map(dto,JobApplication.class);
		
		application.setStatus(ApplicationStatus.PENDING);
		application.setAppliedAt(LocalDateTime.now());
		application.setUpadtedAt(LocalDateTime.now());
		
		JobApplication savedApplication = jobApplicationRepository.save(application);
		
		return ApiResponse.success("Successfully Applied",
				modelMapper.map(savedApplication,JobApplicationDTO.class));

	}
	
	//---------------Get User Application--------------

	@Override
	public ApiResponse<List<JobApplicationDTO>> getUserApplication(Long userId) {
		
	
		List<JobApplicationDTO> applications =
                jobApplicationRepository.findByUserId(userId)
                        .stream()
                        .map(app ->
                                modelMapper.map(app, JobApplicationDTO.class))
                        .collect(Collectors.toList());
		
		if(applications.isEmpty()) {
			throw new JobApplicationNotFoundException("Application not found");
                  
		}
		

        return ApiResponse.success(
                "Applications retrieved successfully",
                applications
        );
	}
			//-------------- Get Application By ID-----------
	@Override
	public ApiResponse<JobApplicationDTO> getApplication(Long applicationId) {
		
		JobApplication application =
                jobApplicationRepository.findById(applicationId)
                        .orElseThrow(() ->
                                new JobApplicationNotFoundException(
                                        "Application not found"));

        return ApiResponse.success(
                "Application retrieved successfully",
                modelMapper.map(application, JobApplicationDTO.class)
        );

	}

    // ---------------- UPDATE APPLICATION STATUS ----------------
	
	
	@Override
	public ApiResponse<JobApplicationDTO> updateApplicationStatus(Long applicationId, ApplicationStatus status) {

    JobApplication application = jobApplicationRepository.findById(applicationId)
    		.orElseThrow(() -> new JobApplicationNotFoundException("Application Not Found"));
                    

    application.setStatus(status);
    application.setUpadtedAt(LocalDateTime.now());

    JobApplication updatedApplication =
            jobApplicationRepository.save(application);

    return ApiResponse.success(
            "Application status updated successfully",
            modelMapper.map(updatedApplication, JobApplicationDTO.class)
    );
	}
        
        // ---------------- WITHDRAW APPLICATION ----------------

	@Override
	public ApiResponse<Void> withdrawApplication(Long applicationId, Long userId) {
		 JobApplication application =
	                jobApplicationRepository.findById(applicationId)
	                        .orElseThrow(() ->
	                                new JobApplicationNotFoundException(
	                                        "Application not found"));

	        if (!application.getUserId().equals(userId)) {
	            throw new UnauthorizedActionException(
	                    "You are not allowed to withdraw this application");
	        }

	        application.setStatus(
	                ApplicationStatus.WITHDRAWN);
	        application.setUpadtedAt(LocalDateTime.now());

	        jobApplicationRepository.save(application);

	        return ApiResponse.success(
	                "Application withdrawn successfully",
	                null
	        );
	    }
	}


