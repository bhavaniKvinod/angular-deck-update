package com.htc.jobportal.serviceimpl;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.htc.jobportal.entity.Employer;
import com.htc.jobportal.entity.Job;
import com.htc.jobportal.entity.User;
import com.htc.jobportal.exception.ResourceNotFoundException;
import com.htc.jobportal.exception.UserNotFoundException;
import com.htc.jobportal.repository.JobRepository;
import com.htc.jobportal.repository.UserRepository;
import com.htc.jobportal.service.JobService;

@Service
public class JobServiceImpl implements JobService{

	private final JobRepository jobRepository;
	
	private final UserRepository userRepository ;

    public JobServiceImpl(JobRepository jobRepository,UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.userRepository=userRepository;
    }

    @Override
    public Job createJob(Job job) {
    	
    	User user=userRepository.findByEmail(SecurityContextHolder.getContext().getAuthentication().getName()).orElseThrow(()->new UserNotFoundException("user name not found for the given email"));
    	job.setEmployer((Employer) user);
        return jobRepository.save(job);
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with ID: " + id));
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Job updateJob(Long id, Job updatedJob) {
        Job existingJob = getJobById(id);

        existingJob.setTitle(updatedJob.getTitle());
        existingJob.setDescription(updatedJob.getDescription());
        existingJob.setRequirements(updatedJob.getRequirements());
        existingJob.setSalary_range(updatedJob.getSalary_range());
        existingJob.setJob_type(updatedJob.getJob_type());
        existingJob.setPosted_date(updatedJob.getPosted_date());
        existingJob.setStatus(updatedJob.getStatus());
//        existingJob.setEmployer(updatedJob.getEmployer());

        return jobRepository.save(existingJob);
    }

    @Override
    public void deleteJob(Long id) {
        Job job = getJobById(id);
        jobRepository.delete(job);
    }

}
