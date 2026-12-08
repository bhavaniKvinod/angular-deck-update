package com.htc.jobportal.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class JobSeeker extends User{
	private String resume_url;
	private String skills;
	private int exp_years;
	
	@OneToMany(cascade = CascadeType.ALL,mappedBy = "jobSeeker")
	private List<Application> applications = new ArrayList<>();

	public String getResume_url() {
		return resume_url;
	}

	public void setResume_url(String resume_url) {
		this.resume_url = resume_url;
	}

	public String getSkills() {
		return skills;
	}

	public void setSkills(String skills) {
		this.skills = skills;
	}

	public int getExp_years() {
		return exp_years;
	}

	public void setExp_years(int exp_years) {
		this.exp_years = exp_years;
	}

	public List<Application> getApplications() {
		return applications;
	}

	public void setApplications(List<Application> applications) {
		this.applications = applications;
	}
	
	

}
