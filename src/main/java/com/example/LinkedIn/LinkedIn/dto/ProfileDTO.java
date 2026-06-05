package com.example.LinkedIn.LinkedIn.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileDTO {

    private Long id;

    private Integer userId;

    private String bio;

    private String Location;

    private String profilePicture;

    private int experience;

    private String education;

    private String skills;

    private LocalDateTime createdAt;
}
