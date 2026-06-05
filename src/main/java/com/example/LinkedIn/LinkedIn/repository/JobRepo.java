package com.example.LinkedIn.LinkedIn.repository;

import com.example.LinkedIn.LinkedIn.dto.JobDTO;
import com.example.LinkedIn.LinkedIn.entities.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface JobRepo extends JpaRepository<Job, Long> {
    List<Job> findByLocation(String location);

    List<Job> findByTitleContainingIgnoreCaseAndCreatedAtAfter(String title, LocalDateTime past24Hours);

    List<Job> findByPostedBy(Long recruiterId);
}
