package com.example.LinkedIn.LinkedIn.dto;

import com.example.LinkedIn.LinkedIn.enums.ApplicationStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AddJobApplicationDTO {

    @NotNull
    private Long jobId;

    @NotNull
    private Long userId;

    private String resumeUrl;

    private ApplicationStatus status;
}
