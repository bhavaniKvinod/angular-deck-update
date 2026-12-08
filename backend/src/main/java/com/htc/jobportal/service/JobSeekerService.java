package com.htc.jobportal.service;

import java.util.List;

import com.htc.jobportal.entity.JobSeeker;

public interface JobSeekerService {
	JobSeeker saveJobSeeker(JobSeeker jobSeeker);
    JobSeeker getJobSeekerById(Long id);
    List<JobSeeker> getAllJobSeekers();
    JobSeeker updateJobSeeker(Long id, JobSeeker jobSeeker);
    void deleteJobSeeker(Long id);

}
