package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.AddJobApplicationDTO;
import com.example.LinkedIn.LinkedIn.dto.JobApplicationDTO;
import com.example.LinkedIn.LinkedIn.entities.Job;
import com.example.LinkedIn.LinkedIn.entities.JobApplication;
import com.example.LinkedIn.LinkedIn.entities.Notification;
import com.example.LinkedIn.LinkedIn.enums.ApplicationStatus;
import com.example.LinkedIn.LinkedIn.enums.NotificationType;
import com.example.LinkedIn.LinkedIn.repository.JobApplicationRepo;
import com.example.LinkedIn.LinkedIn.repository.JobRepo;
import com.example.LinkedIn.LinkedIn.repository.NotificationRepo;
import com.example.LinkedIn.LinkedIn.service.JobApplicationService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepo jobApplicationRepo;
    private final JobRepo  jobRepo;
    private final ModelMapper modelMapper;
    private final NotificationRepo notificationRepo;

    @Override
    public JobApplicationDTO applyForJob(AddJobApplicationDTO dto) {
        Job job = jobRepo.findById(dto.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + dto.getJobId()));

        JobApplication application = JobApplication.builder()
                .job(job)
                .userId(dto.getUserId())
                .resumeUrl(dto.getResumeUrl())
                .status(dto.getStatus() != null ? dto.getStatus() : ApplicationStatus.APPLIED)
                .build();

        JobApplication saved = jobApplicationRepo.save(application);
        return mapToDTO(saved);
    }

    @Override
    public List<JobApplicationDTO> getApplicationsByJob(Long jobId) {
        return jobApplicationRepo.findByJobId(jobId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public List<JobApplicationDTO> getApplicationsByUser(Long userId) {
        return jobApplicationRepo.findByUserId(userId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public JobApplicationDTO updateApplicationStatus(Long id, AddJobApplicationDTO dto) {
        JobApplication application = jobApplicationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found with id: " + id));

        if (dto.getStatus() != null) application.setStatus(dto.getStatus());
        if (dto.getResumeUrl() != null) application.setResumeUrl(dto.getResumeUrl());

        JobApplication updated = jobApplicationRepo.save(application);

        // notify applicant when status changes
        notificationRepo.save(Notification.builder()
                .userId(updated.getUserId())
                .type(NotificationType.JOB)
                .message("Your application status has been updated to: " + updated.getStatus())
                .build());

        return mapToDTO(updated);
    }

    @Override
    public void deleteApplication(Long id) {
        jobApplicationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found with id: " + id));
        jobApplicationRepo.deleteById(id);
    }

    private JobApplicationDTO mapToDTO(JobApplication application) {
        return JobApplicationDTO.builder()
                .id(application.getId())
                .jobId(application.getJob().getId())
                .userId(application.getUserId())
                .resumeUrl(application.getResumeUrl())
                .status(application.getStatus())
                .appliedAt(application.getAppliedAt())
                .build();
    }

}
