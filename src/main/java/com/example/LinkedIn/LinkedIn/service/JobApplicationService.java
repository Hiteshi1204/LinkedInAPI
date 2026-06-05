package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.AddJobApplicationDTO;
import com.example.LinkedIn.LinkedIn.dto.JobApplicationDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface JobApplicationService {
    JobApplicationDTO applyForJob(@Valid AddJobApplicationDTO dto);

    List<JobApplicationDTO> getApplicationsByJob(Long jobId);

    List<JobApplicationDTO> getApplicationsByUser(Long userId);

    JobApplicationDTO updateApplicationStatus(Long id, AddJobApplicationDTO dto);

    void deleteApplication(Long id);
}
