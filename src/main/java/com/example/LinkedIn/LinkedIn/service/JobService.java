package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.AddJobDTO;
import com.example.LinkedIn.LinkedIn.dto.JobDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface JobService {
    JobDTO postNewJob(@Valid AddJobDTO addJobDTO);

    List<JobDTO> getJobsByLocation(String location);

    JobDTO getJobById(long id);

    List<JobDTO> getRecentJobsByTitle(String title);

    JobDTO updateJob(long id, @Valid AddJobDTO addJobDTO);

    void deleteJob(long id);

    List<JobDTO> getJobsPostedBy(long recruiterId);
}
