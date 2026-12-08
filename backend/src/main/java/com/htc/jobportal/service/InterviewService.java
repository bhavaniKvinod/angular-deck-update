package com.htc.jobportal.service;

import java.util.List;

import com.htc.jobportal.entity.Interview;

public interface InterviewService {
	Interview createInterview(Interview interview);
    Interview getInterviewById(Long id);
    List<Interview> getAllInterviews();
    Interview updateInterview(Long id, Interview interview);
    void deleteInterview(Long id);

}
