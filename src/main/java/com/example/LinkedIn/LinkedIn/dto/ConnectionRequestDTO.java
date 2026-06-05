package com.example.LinkedIn.LinkedIn.dto;


import com.example.LinkedIn.LinkedIn.enums.Status;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConnectionRequestDTO {

    private Long id;

    @NotNull(message = "Sender ID is required")
    private Long senderId;

    @NotNull(message = "Receiver ID is required")
    private Long receiverId;

    private Status status;

    private LocalDateTime createdAt;
}
