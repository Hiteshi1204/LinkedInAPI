package com.example.LinkedIn.LinkedIn.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JobDTO {

    private Long id;
    private Long postedBy;
    private String title;
    private String description;
    private String location;
    private String companyName;
    private LocalDateTime createdAt;
}
