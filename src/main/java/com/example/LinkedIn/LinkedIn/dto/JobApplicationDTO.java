package com.example.LinkedIn.LinkedIn.dto;

import com.example.LinkedIn.LinkedIn.enums.ApplicationStatus;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class JobApplicationDTO {

    private Long id;
    private Long jobId;
    private Long userId;
    private String resumeUrl;
    private ApplicationStatus status;
    private LocalDateTime appliedAt;
}
