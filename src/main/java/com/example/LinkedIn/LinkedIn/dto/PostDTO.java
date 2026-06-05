package com.example.LinkedIn.LinkedIn.dto;

import com.example.LinkedIn.LinkedIn.enums.Visibility;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostDTO {

    private Long id;

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Content cannot be empty")
    private String content;

    private String imageUrl;

    @NotNull(message = "Visibility is required")
    private Visibility visibility;

    private LocalDateTime createdAt;

}
