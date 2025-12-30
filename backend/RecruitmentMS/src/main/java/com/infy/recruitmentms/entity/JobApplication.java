package com.infy.recruitmentms.entity;

import java.time.LocalDateTime;

import com.infy.recruitmentms.enums.ApplicationStatus;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name ="job_applications")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobApplication {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	@Column(nullable = false)
	private Long jobId;
	
	@Column(nullable = false)
	private Long userId;
	
	private String resumeUrl;
	private String coverLetter;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private ApplicationStatus status;
	
//	@Column(nullable = false)
	private LocalDateTime appliedAt=LocalDateTime.now();
	private LocalDateTime upadtedAt=LocalDateTime.now();

}
