package com.abisaya.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.abisaya.jobportal.model.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

}