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
public class AddMessageDTO {

    @NotNull
    private Long senderId;

    @NotBlank
    private String content;

}
