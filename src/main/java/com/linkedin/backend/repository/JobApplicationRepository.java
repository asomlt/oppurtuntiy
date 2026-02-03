package com.linkedin.backend.repository;

import com.linkedin.backend.entity.JobApplication;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
	List<JobApplication> findByJob_Id(Long jobId);
	List<JobApplication> findByApplicant_Id(Long userId);

}
