package com.infy.recruitmentms.entity;

import java.time.LocalDateTime;

import com.infy.recruitmentms.enums.JobType;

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
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false,length=200)
	private String title;
	
	@Column(nullable = false,length=100)
	private String company;
	
	@Column(nullable = false,columnDefinition = "TEXT")
	private String description;
	
	@Column(nullable = false,length=100)
	private String location;
	
	@Column(nullable = false,length=50)
	private String category;
	
	@Column(nullable = false,length=50)
	@Enumerated(EnumType.STRING)
	private JobType jobType;
	
	private String salaryRange;
	private String requirements;
	
	@Column
	private LocalDateTime postesAt = LocalDateTime.now();
	
	@Column(nullable = false)
	private Boolean isActive = true;



}
