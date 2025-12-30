package com.infy.recruitmentms.dto;

import java.time.LocalDateTime;

import com.infy.recruitmentms.enums.JobType;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class JobDTO {

	private long id;

	@NotBlank(message = "{job.valid.title}")
	private String title;

	@NotBlank(message = "{job.valid.company}")
	private String company;
	
	@NotBlank(message = "{job.valid.description}")
	private String description;
	
	@NotBlank(message = "{job.valid.location}")
	private String location;
	
	@NotBlank(message = "{job.valid.category}")
	private String category;
	
	private JobType jobType;

	
	private String salaryRange;
	private String requirements;
	private LocalDateTime postedAt= LocalDateTime.now();
	private Boolean isActive;

}
