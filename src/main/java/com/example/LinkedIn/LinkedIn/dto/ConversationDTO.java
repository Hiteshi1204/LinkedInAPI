package com.example.LinkedIn.LinkedIn.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConversationDTO {

    private Long id;
    private Long user1Id;
    private Long user2Id;
    private LocalDateTime createdAt;
    private List<MessageDTO> messages;
}
