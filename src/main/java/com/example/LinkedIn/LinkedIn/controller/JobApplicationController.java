package com.example.LinkedIn.LinkedIn.controller;

import com.example.LinkedIn.LinkedIn.dto.AddJobApplicationDTO;
import com.example.LinkedIn.LinkedIn.dto.JobApplicationDTO;
import com.example.LinkedIn.LinkedIn.service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/job_applications")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @PostMapping
    public ResponseEntity<JobApplicationDTO> applyForJob(
            @RequestBody @Valid AddJobApplicationDTO dto)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobApplicationService.applyForJob(dto));
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<JobApplicationDTO>> getApplicationsByJob(
            @PathVariable Long jobId) {
        List<JobApplicationDTO> applications = jobApplicationService.getApplicationsByJob(jobId);
        if (applications.isEmpty())
            return ResponseEntity.noContent().build();
        return ResponseEntity.ok(applications);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<JobApplicationDTO>> getApplicationsByUser(
            @PathVariable Long userId) {
        List<JobApplicationDTO> applications = jobApplicationService.getApplicationsByUser(userId);
        if (applications.isEmpty())
            return ResponseEntity.noContent().build();
        return ResponseEntity.ok(applications);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<JobApplicationDTO> updateStatus(
            @PathVariable Long id,
            @RequestBody AddJobApplicationDTO dto) {
        return ResponseEntity.ok(jobApplicationService.updateApplicationStatus(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteApplication(@PathVariable Long id) {
        jobApplicationService.deleteApplication(id);
        return ResponseEntity.ok("Job Application deleted successfully");
    }
}
