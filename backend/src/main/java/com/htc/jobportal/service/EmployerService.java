package com.htc.jobportal.service;

import java.util.List;

import com.htc.jobportal.entity.Employer;

public interface EmployerService {
	Employer createEmployer(Employer employer);
    Employer updateEmployer(Long id, Employer employer);
    Employer getEmployerById(Long id);
    List<Employer> getAllEmployers();
    void deleteEmployer(Long id);

}
