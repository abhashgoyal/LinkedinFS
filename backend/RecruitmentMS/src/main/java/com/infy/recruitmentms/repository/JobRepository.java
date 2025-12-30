package com.infy.recruitmentms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.infy.recruitmentms.entity.Job;
import com.infy.recruitmentms.enums.JobType;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
	
	List<Job> findByIsActiveTrue();
	
	@Query("SELECT j FROM Job j WHERE j.isActive = true AND " +
			"(:category IS NULL OR j.category = :category) AND " +
			"(:location IS NULL OR j.location LIKE CONCAT('%',:location,'%')) AND " + 
			"(:jobType IS NULL OR j.jobType =:jobType)")
			List<Job> findByJobsByFilters(@Param("category") String category,
										@Param("location") String location,
										@Param("jobType") JobType jobType);
	
/* We can use JpaSpecificationExcetor 
 * as A method 2 for Non Functional  Requirements
 * it will make this @Query Method more scalable
 * Didn't use the query method as it is very complex 
 * since multiple query method needed to be added for filtering
  */

}
