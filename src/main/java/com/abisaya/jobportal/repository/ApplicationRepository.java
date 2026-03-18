package com.abisaya.jobportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.abisaya.jobportal.model.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    @Query(value = """
            SELECT a.name, a.email, j.title, j.company
            FROM application a
            JOIN job j ON a.job_id = j.id
            """, nativeQuery = true)
    List<Object[]> getApplicationsWithJob();

}