package com.htc.jobportal.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Interview {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long interview_id;
	private LocalDate sched_date;
	@Enumerated(EnumType.STRING)
	private Mode mode;
	private String feedback; 
	@Enumerated(EnumType.STRING)
	private Result result;
	
	@ManyToOne
	@JoinColumn(name="app_id")
	private Application application;

	public LocalDate getSched_date() {
		return sched_date;
	}

	public void setSched_date(LocalDate sched_date) {
		this.sched_date = sched_date;
	}

	public Mode getMode() {
		return mode;
	}

	public void setMode(Mode mode) {
		this.mode = mode;
	}

	public String getFeedback() {
		return feedback;
	}

	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}

	public Result getResult() {
		return result;
	}

	public void setResult(Result result) {
		this.result = result;
	}

	public Application getApplication() {
		return application;
	}

	public void setApplication(Application application) {
		this.application = application;
	}
	
	

}
