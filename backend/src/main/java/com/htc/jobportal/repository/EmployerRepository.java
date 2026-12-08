package com.htc.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.htc.jobportal.entity.Employer;

@Repository
public interface EmployerRepository extends JpaRepository<Employer, Long>{

}
