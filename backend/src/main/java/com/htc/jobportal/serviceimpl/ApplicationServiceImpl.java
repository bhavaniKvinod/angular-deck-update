package com.htc.jobportal.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.jobportal.entity.Application;
import com.htc.jobportal.exception.ResourceNotFoundException;
import com.htc.jobportal.repository.ApplicationRepository;
import com.htc.jobportal.service.ApplicationService;

@Service
public class ApplicationServiceImpl implements ApplicationService{
	@Autowired
    private ApplicationRepository applicationRepository;

    @Override
    public Application createApplication(Application application) {
        return applicationRepository.save(application);
    }

    @Override
    public Application getApplicationById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with id: " + id));
    }

    @Override
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    @Override
    public Application updateApplication(Long id, Application applicationDetails) {
        Application existing = getApplicationById(id);
        existing.setApplied_date(applicationDetails.getApplied_date());
        existing.setStatus(applicationDetails.getStatus());
        existing.setJob(applicationDetails.getJob());
        existing.setJobSeeker(applicationDetails.getJobSeeker());
        existing.setInterviews(applicationDetails.getInterviews());
        return applicationRepository.save(existing);
    }

    @Override
    public void deleteApplication(Long id) {
        Application existing = getApplicationById(id);
        applicationRepository.delete(existing);
    }

}
