package com.example.LinkedIn.LinkedIn.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NotNull
public class AddLikeDTO {

    @NotNull(message = "User ID is required")
    private Long userId;

}
