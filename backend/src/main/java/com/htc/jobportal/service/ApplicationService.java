package com.htc.jobportal.service;

import java.util.List;

import com.htc.jobportal.entity.Application;

public interface ApplicationService {
	Application createApplication(Application application);
    Application getApplicationById(Long id);
    List<Application> getAllApplications();
    Application updateApplication(Long id, Application application);
    void deleteApplication(Long id);

}
