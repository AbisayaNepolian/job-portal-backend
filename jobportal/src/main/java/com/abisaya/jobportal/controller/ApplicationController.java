package com.abisaya.jobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abisaya.jobportal.model.Application;
import com.abisaya.jobportal.repository.ApplicationRepository;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    // Apply job
    @PostMapping
    public Application applyJob(@RequestBody Application application) {
        return applicationRepository.save(application);
    }

    // Simple admin view
    @GetMapping
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    // Advanced admin view
    @GetMapping("/details")
    public List<Object[]> getApplicationDetails() {
        return applicationRepository.getApplicationsWithJob();
    }
}