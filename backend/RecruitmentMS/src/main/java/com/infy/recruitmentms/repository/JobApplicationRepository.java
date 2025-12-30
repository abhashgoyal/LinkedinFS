package com.infy.recruitmentms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infy.recruitmentms.entity.JobApplication;
import com.infy.recruitmentms.enums.ApplicationStatus;

import java.util.List;
import java.util.Optional;


@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
	
	List<JobApplication> findByUserId(Long userId);
	List<JobApplication> findByJobId(Long jobId);
	Optional<JobApplication> findByJobIdAndUserId(Long jobId,Long userId);
	List<JobApplication> findByUserIdAndStatus(Long userId , ApplicationStatus status);
	
}
 