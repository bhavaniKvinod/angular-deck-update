package com.htc.jobportal.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.htc.jobportal.entity.Interview;
import com.htc.jobportal.exception.InterviewNotFoundException;
import com.htc.jobportal.repository.InterviewRepository;
import com.htc.jobportal.service.InterviewService;

@Service
public class InterviewServiceImpl implements InterviewService {
	private final InterviewRepository interviewRepository;

    public InterviewServiceImpl(InterviewRepository interviewRepository) {
        this.interviewRepository = interviewRepository;
    }

    @Override
    public Interview createInterview(Interview interview) {
        return interviewRepository.save(interview);
    }

    @Override
    public Interview getInterviewById(Long id) {
        return interviewRepository.findById(id)
                .orElseThrow(() -> new InterviewNotFoundException("Interview not found with id: " + id));
    }
    
    @Override
    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    @Override
    public Interview updateInterview(Long id, Interview interviewDetails) {
        Interview existing = getInterviewById(id);
        existing.setSched_date(interviewDetails.getSched_date());
        existing.setMode(interviewDetails.getMode());
        existing.setFeedback(interviewDetails.getFeedback());
        existing.setResult(interviewDetails.getResult());
        existing.setApplication(interviewDetails.getApplication());
        return interviewRepository.save(existing);
    }
    
    @Override
    public void deleteInterview(Long id) {
        Interview interview = getInterviewById(id);
        interviewRepository.delete(interview);
    }

}
