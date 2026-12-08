package com.htc.jobportal.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.jobportal.entity.JobSeeker;
import com.htc.jobportal.exception.ResourceNotFoundException;
import com.htc.jobportal.repository.JobSeekerRepository;
import com.htc.jobportal.service.JobSeekerService;

@Service
public class JobSeekerServiceImpl implements JobSeekerService{
	@Autowired
    private JobSeekerRepository jobSeekerRepository;

    @Override
    public JobSeeker saveJobSeeker(JobSeeker jobSeeker) {
        return jobSeekerRepository.save(jobSeeker);
    }

    @Override
    public JobSeeker getJobSeekerById(Long id) {
        return jobSeekerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("JobSeeker not found with id: " + id));
    }

    @Override
    public List<JobSeeker> getAllJobSeekers() {
        return jobSeekerRepository.findAll();
    }
    
    @Override
    public JobSeeker updateJobSeeker(Long id, JobSeeker jobSeekerDetails) {
        JobSeeker jobSeeker = getJobSeekerById(id);

        jobSeeker.setResume_url(jobSeekerDetails.getResume_url());
        jobSeeker.setSkills(jobSeekerDetails.getSkills());
        jobSeeker.setExp_years(jobSeekerDetails.getExp_years());

        return jobSeekerRepository.save(jobSeeker);
    }

    @Override
    public void deleteJobSeeker(Long id) {
        JobSeeker jobSeeker = getJobSeekerById(id);
        jobSeekerRepository.delete(jobSeeker);
    }
    

}
