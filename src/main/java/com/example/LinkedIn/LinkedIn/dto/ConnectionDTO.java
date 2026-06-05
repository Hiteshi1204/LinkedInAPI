package com.example.LinkedIn.LinkedIn.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConnectionDTO {

    private Long id;

    @NotNull(message = "User1 ID is required")
    private Long user1Id;

    @NotNull(message = "User2 ID is required")
    private Long user2Id;

    private LocalDateTime createdAt;
}
