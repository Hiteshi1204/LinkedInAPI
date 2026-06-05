package com.example.LinkedIn.LinkedIn.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddCommentDTO {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Comment cannot be empty")
    private String content;
}
