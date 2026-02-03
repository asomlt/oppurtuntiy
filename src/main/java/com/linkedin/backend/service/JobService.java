package com.linkedin.backend.service;

import com.linkedin.backend.dto.*;

import java.util.List;

public interface JobService {

    JobResponse postJob(Long recruiterId, JobRequest request);

    void applyToJob(Long userId, Long jobId);

    List<JobResponse> getAllJobs();

    List<JobApplicationResponse> getApplicationsForJob(Long jobId);

    List<JobResponse> getJobsAppliedByUser(Long userId);
}
