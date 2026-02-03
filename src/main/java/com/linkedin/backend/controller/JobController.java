package com.linkedin.backend.controller;

import com.linkedin.backend.dto.*;
import com.linkedin.backend.service.JobService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    // ================================
    // POST JOB (Recruiter from JWT)
    // ================================
    @PostMapping("/post")
    public JobResponse postJob(
            HttpServletRequest request,
            @RequestBody JobRequest jobRequest) {

        Long userAccountId =
                (Long) request.getAttribute("userAccountId");

        // recruiterId = logged-in user
        return jobService.postJob(userAccountId, jobRequest);
    }

    // ================================
    // APPLY FOR JOB (User from JWT)
    // ================================
    @PostMapping("/apply/{jobId}")
    public String apply(
            @PathVariable Long jobId,
            HttpServletRequest request) {

        Long userAccountId =
                (Long) request.getAttribute("userAccountId");

        jobService.applyToJob(userAccountId, jobId);
        return "Applied successfully";
    }

    // ================================
    // VIEW ALL JOBS
    // ================================
    @GetMapping
    public List<JobResponse> getAllJobs() {
        return jobService.getAllJobs();
    }

    // ================================
    // VIEW APPLICATIONS FOR A JOB
    // (Recruiter/Admin use case)
    // ================================
    @GetMapping("/{jobId}/applications")
    public List<JobApplicationResponse> getApplications(
            @PathVariable Long jobId) {

        return jobService.getApplicationsForJob(jobId);
    }

    // ================================
    // VIEW JOBS APPLIED BY LOGGED-IN USER
    // ================================
    @GetMapping("/applied")
    public List<JobResponse> appliedJobs(
            HttpServletRequest request) {

        Long userAccountId =
                (Long) request.getAttribute("userAccountId");

        return jobService.getJobsAppliedByUser(userAccountId);
    }
}
