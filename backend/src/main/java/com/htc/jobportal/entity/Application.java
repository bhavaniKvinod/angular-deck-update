package com.htc.jobportal.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Application {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long app_id;
	private LocalDate applied_date;
	@Enumerated(EnumType.STRING)
	private ApplicationStatus status;
	
	@ManyToOne
	@JoinColumn(name="job_id")
	private Job job;
	
	@ManyToOne
	@JoinColumn(name="seeker_id")
	private JobSeeker jobSeeker;
	
	@OneToMany(cascade = CascadeType.ALL,mappedBy = "application")
	private List<Interview> interviews = new ArrayList<>();

	public LocalDate getApplied_date() {
		return applied_date;
	}

	public void setApplied_date(LocalDate applied_date) {
		this.applied_date = applied_date;
	}

	public ApplicationStatus getStatus() {
		return status;
	}

	public void setStatus(ApplicationStatus status) {
		this.status = status;
	}

	public Job getJob() {
		return job;
	}

	public void setJob(Job job) {
		this.job = job;
	}

	public JobSeeker getJobSeeker() {
		return jobSeeker;
	}

	public void setJobSeeker(JobSeeker jobSeeker) {
		this.jobSeeker = jobSeeker;
	}

	public List<Interview> getInterviews() {
		return interviews;
	}

	public void setInterviews(List<Interview> interviews) {
		this.interviews = interviews;
	}
	
	

}
