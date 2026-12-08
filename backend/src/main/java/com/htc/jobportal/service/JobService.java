package com.htc.jobportal.service;

import java.util.List;

import com.htc.jobportal.entity.Job;

public interface JobService {
	Job createJob(Job job);
    Job getJobById(Long id);
    List<Job> getAllJobs();
    Job updateJob(Long id, Job job);
    void deleteJob(Long id);

}
