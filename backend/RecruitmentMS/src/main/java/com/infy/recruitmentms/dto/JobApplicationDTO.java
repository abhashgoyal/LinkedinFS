package com.infy.recruitmentms.dto;

import java.time.LocalDateTime;

import com.infy.recruitmentms.enums.ApplicationStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class JobApplicationDTO {
	
	private Long id;
	
	@NotNull(message="{jobApplication.valid.jobId}")
	private Long jobId;
	
	@NotNull(message="{jobApplication.valid.userId}")
	private Long userId;
	
	private String resumeUrl;
	private String coverLetter;
	private ApplicationStatus status;
	private LocalDateTime appliedAt;
	private LocalDateTime updatedAt;

}
