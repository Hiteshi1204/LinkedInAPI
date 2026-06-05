package com.example.LinkedIn.LinkedIn.dto;

import com.example.LinkedIn.LinkedIn.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    private Long id;

    private String name;

    private String email;

    private String password;

    private Role role;

    private LocalDateTime createdAt;

}
