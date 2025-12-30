package com.infy.recruitmentms.service;

import java.util.List;

import com.infy.recruitmentms.dto.ApiResponse;
import com.infy.recruitmentms.dto.JobApplicationDTO;
import com.infy.recruitmentms.enums.ApplicationStatus;

public interface JobApplicationService {
	
	ApiResponse<JobApplicationDTO> applyForJob(JobApplicationDTO dto);
	ApiResponse<List<JobApplicationDTO>> getUserApplication(Long userId);
	ApiResponse<JobApplicationDTO> getApplication(Long applicationId);
	ApiResponse<JobApplicationDTO> updateApplicationStatus(
			Long applicationId,
			ApplicationStatus status
			);
	ApiResponse<Void> withdrawApplication(Long applicationId,Long userId);
	

}
