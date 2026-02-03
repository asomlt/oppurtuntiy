package com.linkedin.backend.service.impl;

import com.linkedin.backend.dto.*;
import com.linkedin.backend.entity.*;
import com.linkedin.backend.repository.*;
import com.linkedin.backend.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Override
    public JobResponse postJob(Long recruiterId, JobRequest request) {
        UserProfile recruiter = userProfileRepository.findById(recruiterId)
                .orElseThrow(() -> new RuntimeException("Recruiter not found"));

        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setCompany(request.getCompany());
        job.setPostedBy(recruiter);

        jobRepository.save(job);

        return mapJob(job);
    }

    @Override
    public void applyToJob(Long userId, Long jobId) {
        UserProfile user = userProfileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        JobApplication application = new JobApplication();
        application.setApplicant(user);
        application.setJob(job);

        jobApplicationRepository.save(application);
    }

    @Override
    public List<JobResponse> getAllJobs() {
        List<Job> jobs = jobRepository.findAll();
        List<JobResponse> res = new ArrayList<>();

        for (Job j : jobs) {
            res.add(mapJob(j));
        }
        return res;
    }

    @Override
    public List<JobApplicationResponse> getApplicationsForJob(Long jobId) {
        List<JobApplication> list =
                jobApplicationRepository.findByJob_Id(jobId);

        List<JobApplicationResponse> res = new ArrayList<>();
        for (JobApplication ja : list) {
            JobApplicationResponse dto = new JobApplicationResponse();
            dto.setApplicationId(ja.getId());
            dto.setApplicantId(ja.getApplicant().getId());
            dto.setApplicantName(ja.getApplicant().getFullName());
            res.add(dto);
        }
        return res;
    }

    @Override
    public List<JobResponse> getJobsAppliedByUser(Long userId) {
        List<JobApplication> list =
                jobApplicationRepository.findByApplicant_Id(userId);

        List<JobResponse> res = new ArrayList<>();
        for (JobApplication ja : list) {
            res.add(mapJob(ja.getJob()));
        }
        return res;
    }

    private JobResponse mapJob(Job job) {
        JobResponse r = new JobResponse();
        r.setJobId(job.getId());
        r.setTitle(job.getTitle());
        r.setCompany(job.getCompany());
        r.setLocation(job.getLocation());
        return r;
    }
}
