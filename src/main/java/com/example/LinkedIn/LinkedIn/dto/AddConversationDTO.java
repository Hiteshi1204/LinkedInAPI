package com.example.LinkedIn.LinkedIn.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddConversationDTO {

    @NotNull
    private Long user1Id;

    @NotNull
    private Long user2Id;

}
