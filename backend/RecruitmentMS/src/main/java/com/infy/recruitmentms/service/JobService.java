package com.infy.recruitmentms.service;

import java.util.List;

import com.infy.recruitmentms.dto.ApiResponse;
import com.infy.recruitmentms.dto.JobDTO;
import com.infy.recruitmentms.enums.JobType;

public interface JobService {
	
	ApiResponse<JobDTO> createJob(JobDTO jobDTO);
	
	ApiResponse<JobDTO> getJob(Long jobId);
	
	ApiResponse<List<JobDTO>> getAllActiveJobs();
	
	ApiResponse<List<JobDTO>> searchJobs(
			String category,
			String location,
			JobType jobType);
	


}
