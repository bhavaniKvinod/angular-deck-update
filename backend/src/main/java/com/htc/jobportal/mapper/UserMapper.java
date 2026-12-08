package com.htc.jobportal.mapper;

import com.htc.jobportal.DTO.EmployerDTO;
import com.htc.jobportal.DTO.JobSeekerDTO;
import com.htc.jobportal.DTO.UserDTO;
import com.htc.jobportal.entity.Employer;
import com.htc.jobportal.entity.JobSeeker;
import com.htc.jobportal.entity.User;

public class UserMapper {
	public static UserDTO toDTO(User user) {
        if (user instanceof JobSeeker) {
            JobSeeker js = (JobSeeker) user;
            JobSeekerDTO dto = new JobSeekerDTO();
            copyCommonFieldsToDTO(user, dto);
            dto.setResumeUrl(js.getResume_url());
            dto.setSkills(js.getSkills());
            dto.setExpYears(js.getExp_years());
            return dto;
        } else if (user instanceof Employer) {
            Employer emp = (Employer) user;
            EmployerDTO dto = new EmployerDTO();
            copyCommonFieldsToDTO(user, dto);
            dto.setCompanyName(emp.getCompany_name());
            dto.setIndustry(emp.getIndustry());
            dto.setLocation(emp.getLocation());
            return dto;
        }
        return null;
    }
	
	public static User toEntity(UserDTO dto) {
        if (dto instanceof JobSeekerDTO) {
            JobSeekerDTO jsDTO = (JobSeekerDTO) dto;
            JobSeeker js = new JobSeeker();
            copyCommonFieldsToEntity(dto, js);
            js.setResume_url(jsDTO.getResumeUrl());
            js.setSkills(jsDTO.getSkills());
            js.setExp_years(jsDTO.getExpYears());
            return js;
        } else if (dto instanceof EmployerDTO) {
            EmployerDTO empDTO = (EmployerDTO) dto;
            Employer emp = new Employer();
            copyCommonFieldsToEntity(dto, emp);
            emp.setCompany_name(empDTO.getCompanyName());
            emp.setIndustry(empDTO.getIndustry());
            emp.setLocation(empDTO.getLocation());
            return emp;
        }
        return null;
    }
	
	private static void copyCommonFieldsToDTO(User source, UserDTO target) {
        target.setUserId(source.getUser_id());
        target.setFirstName(source.getFirst_name());
        target.setLastName(source.getLast_name());
        target.setEmail(source.getEmail());
        target.setPassword(source.getPassword());
        target.setAddress(source.getAddress());
        target.setRole(source.getRole());
    }

    private static void copyCommonFieldsToEntity(UserDTO source, User target) {
        target.setFirst_name(source.getFirstName());
        target.setLast_name(source.getLastName());
        target.setEmail(source.getEmail());
        target.setPassword(source.getPassword());
        target.setAddress(source.getAddress());
        target.setRole(source.getRole());
    }

}
