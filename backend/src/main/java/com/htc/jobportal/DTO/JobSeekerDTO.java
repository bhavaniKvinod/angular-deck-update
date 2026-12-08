package com.htc.jobportal.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class JobSeekerDTO extends UserDTO{
	@NotBlank(message = "Resume URL is required")
    private String resumeUrl;

    @NotBlank(message = "Skills are required")
    private String skills;

    @NotNull(message = "Experience years are required")
    @Positive(message = "Experience years must be positive")
    private Integer expYears;

    public String getResumeUrl() {
        return resumeUrl;
    }
    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }
    
    public String getSkills() {
        return skills;
    }
    public void setSkills(String skills) {
        this.skills = skills;
    }
    public Integer getExpYears() {
        return expYears;
    }
    public void setExpYears(Integer expYears) {
        this.expYears = expYears;
    }

}
