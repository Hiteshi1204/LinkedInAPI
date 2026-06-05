package com.example.LinkedIn.LinkedIn.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddJobDTO {

    private Long postedBy;

    private String title;

    private String description;

    private String location;

    private String companyName;
}
