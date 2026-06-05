package com.example.LinkedIn.LinkedIn.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddProfileDTO {

    @NotBlank(message = "Headline is required")
    private String headline;

    private String bio;

    private String location;

    private String profilePictureUrl;

    private String experience;

    private String education;

    private List<String> skills;
}