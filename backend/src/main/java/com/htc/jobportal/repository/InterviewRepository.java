package com.htc.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.htc.jobportal.entity.Interview;

@Repository
public interface InterviewRepository extends JpaRepository<Interview, Long>{

}
