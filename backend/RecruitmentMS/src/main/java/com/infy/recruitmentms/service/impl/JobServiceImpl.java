package com.infy.recruitmentms.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infy.recruitmentms.dto.ApiResponse;
import com.infy.recruitmentms.dto.JobDTO;
import com.infy.recruitmentms.entity.Job;
import com.infy.recruitmentms.enums.JobType;
import com.infy.recruitmentms.exception.JobNotFoundException;
import com.infy.recruitmentms.repository.JobRepository;
import com.infy.recruitmentms.service.JobService;


import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@Transactional
public class JobServiceImpl implements JobService {

	@Autowired
	private JobRepository jobRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public ApiResponse<JobDTO> createJob(JobDTO jobDTO) {
		System.out.println("****************");
		Job job = modelMapper.map(jobDTO, Job.class);
		job.setIsActive(true);
		job.setPostesAt(LocalDateTime.now());

		Job savedJob = jobRepository.save(job);
		JobDTO response = modelMapper.map(savedJob, JobDTO.class);
		log.info("User registered successfully with id: {}", savedJob.getId());

		return ApiResponse.success("Job Created Successfully", response);

	}

	@Override
	public ApiResponse<JobDTO> getJob(Long jobId) {

		Job job = jobRepository.findById(jobId).orElseThrow(() -> new JobNotFoundException("Job Not Found"));

		return ApiResponse.success("Job retrieved successfully", modelMapper.map(job, JobDTO.class));

	}

	@Override
	public ApiResponse<List<JobDTO>> getAllActiveJobs() {
		List<JobDTO> jobs = jobRepository.findByIsActiveTrue().stream().map(job -> modelMapper.map(job, JobDTO.class))
				.collect(Collectors.toList());
		return ApiResponse.success("Job retrieved successfully", jobs);
	}

	@Override
	public ApiResponse<List<JobDTO>> searchJobs(String category, String location, JobType jobType) {

		List<JobDTO> jobs = jobRepository.findByJobsByFilters(category, location, jobType).stream()
				.map(job -> modelMapper.map(job, JobDTO.class)).collect(Collectors.toList());

		return ApiResponse.success("Job retrieved successfully", jobs);
	}

}
