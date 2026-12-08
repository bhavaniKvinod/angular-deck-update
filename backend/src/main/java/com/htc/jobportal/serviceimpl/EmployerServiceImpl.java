package com.htc.jobportal.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.jobportal.entity.Employer;
import com.htc.jobportal.exception.UserNotFoundException;
import com.htc.jobportal.repository.EmployerRepository;
import com.htc.jobportal.service.EmployerService;

@Service
public class EmployerServiceImpl implements EmployerService{
	@Autowired
    private EmployerRepository employerRepository;

    @Override
    public Employer createEmployer(Employer employer) {
        return employerRepository.save(employer);
    }

    @Override
    public Employer updateEmployer(Long id, Employer employerDetails) {
        Employer employer = employerRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Employer not found with id: " + id));

        employer.setCompany_name(employerDetails.getCompany_name());
        employer.setIndustry(employerDetails.getIndustry());
        employer.setLocation(employerDetails.getLocation());

        return employerRepository.save(employer);
    }

    @Override
    public Employer getEmployerById(Long id) {
        return employerRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Employer not found with id: " + id));
    }

    @Override
    public List<Employer> getAllEmployers() {
        return employerRepository.findAll();
    }

    @Override
    public void deleteEmployer(Long id) {
        Employer employer = employerRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Employer not found with id: " + id));
        employerRepository.delete(employer);
    }


}
