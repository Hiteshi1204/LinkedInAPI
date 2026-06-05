package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.AddJobDTO;
import com.example.LinkedIn.LinkedIn.dto.JobDTO;
import com.example.LinkedIn.LinkedIn.entities.Job;
import com.example.LinkedIn.LinkedIn.exception.ResourceNotFoundException;
import com.example.LinkedIn.LinkedIn.repository.JobRepo;
import com.example.LinkedIn.LinkedIn.repository.UserRepo;
import com.example.LinkedIn.LinkedIn.service.JobService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobRepo jobRepo;
    private final ModelMapper modelMapper;

    @Override
    public JobDTO postNewJob(AddJobDTO addJobDTO) {

        Job job = modelMapper.map(addJobDTO, Job.class);
        return modelMapper.map(jobRepo.save(job), JobDTO.class);
    }

    @Override
    public List<JobDTO> getJobsByLocation(String location) {

        return jobRepo.findByLocation(location)
                .stream()
                .map(job -> JobDTO.builder()
                        .id(job.getId())
                        .postedBy(job.getPostedBy())
                        .title(job.getTitle())
                        .description(job.getDescription())
                        .location(job.getLocation())
                        .companyName(job.getCompanyName())
                        .createdAt(job.getCreatedAt())
                        .build())
                .toList();
    }

    @Override
    public JobDTO getJobById(long id) {
        Job job = jobRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Job not found with Id: " + id));

        JobDTO  jobDTO = modelMapper.map(job, JobDTO.class);
        jobDTO.setId(job.getId());
        return jobDTO;
    }

    @Override
    public List<JobDTO> getRecentJobsByTitle(String title) {
        LocalDateTime past24Hours = LocalDateTime.now().minusHours(24);
        return jobRepo.findByTitleContainingIgnoreCaseAndCreatedAtAfter(title, past24Hours)
                .stream()
                .map(job -> JobDTO.builder()
                        .id(job.getId())
                        .postedBy(job.getPostedBy())
                        .title(job.getTitle())
                        .description(job.getDescription())
                        .location(job.getLocation())
                        .companyName(job.getCompanyName())
                        .createdAt(job.getCreatedAt())
                        .build())
                .toList();
    }

    @Override
    public JobDTO updateJob(long id, AddJobDTO addJobDTO) {
        Job job = jobRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + id));

        if (addJobDTO.getTitle() != null)       job.setTitle(addJobDTO.getTitle());
        if (addJobDTO.getDescription() != null) job.setDescription(addJobDTO.getDescription());
        if (addJobDTO.getLocation() != null)    job.setLocation(addJobDTO.getLocation());
        if (addJobDTO.getCompanyName() != null) job.setCompanyName(addJobDTO.getCompanyName());
        if (addJobDTO.getPostedBy() != null)    job.setPostedBy(addJobDTO.getPostedBy());

        Job updated = jobRepo.save(job);

        return JobDTO.builder()
                .id(updated.getId())
                .postedBy(updated.getPostedBy())
                .title(updated.getTitle())
                .description(updated.getDescription())
                .location(updated.getLocation())
                .companyName(updated.getCompanyName())
                .createdAt(updated.getCreatedAt())
                .build();
    }

    @Override
    public void deleteJob(long id) {
        Job job = jobRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Job not found with id: " + id));

        jobRepo.delete(job);
    }

    @Override
    public List<JobDTO> getJobsPostedBy(long recruiterId) {
        return jobRepo.findByPostedBy(recruiterId)
                .stream()
                .map(job -> JobDTO.builder()
                        .id(job.getId())
                        .postedBy(job.getPostedBy())
                        .title(job.getTitle())
                        .description(job.getDescription())
                        .location(job.getLocation())
                        .companyName(job.getCompanyName())
                        .createdAt(job.getCreatedAt())
                        .build())
                .toList();
    }


}
