package com.example.LinkedIn.LinkedIn.controller;

import com.example.LinkedIn.LinkedIn.dto.AddJobDTO;
import com.example.LinkedIn.LinkedIn.dto.JobDTO;
import com.example.LinkedIn.LinkedIn.service.JobService;
import com.example.LinkedIn.LinkedIn.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    @PostMapping
    public ResponseEntity<JobDTO> createJob(
            @RequestBody @Valid AddJobDTO addJobDTO) {

        return ResponseEntity.status(HttpStatus.CREATED).body(jobService.postNewJob(addJobDTO));
    }

    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<List<JobDTO>> getJobsByRecruiter(
            @PathVariable long recruiterId ){
        List<JobDTO> jobs = jobService.getJobsPostedBy(recruiterId);
        if (jobs.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<JobDTO>> getJobsByLocation(
            @PathVariable String location) {

        List<JobDTO> jobs = jobService.getJobsByLocation(location);
        if (jobs.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/recent/search")
    public ResponseEntity<List<JobDTO>> getRecentJobsByTitle(
            @RequestParam String title) {

        List<JobDTO> jobs = jobService.getRecentJobsByTitle(title);
        if (jobs.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobDTO> getJobById(
            @PathVariable long id) {

        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<JobDTO> updateJob(
            @PathVariable long id,
            @RequestBody @Valid AddJobDTO addJobDTO ){

        return ResponseEntity.ok(jobService.updateJob(id, addJobDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> closeJob(
            @PathVariable long id ){
        jobService.deleteJob(id);
        return ResponseEntity.ok("Post deleted successfully");
    }





}
