package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.AddUserDTO;
import com.example.LinkedIn.LinkedIn.dto.UserDTO;
import jakarta.validation.Valid;

public interface UserService {

    UserDTO addNewUser(@Valid AddUserDTO addUserDTO);

    UserDTO updatedUser(Long userId, @Valid UserDTO userDTO);

    void deleteUser(Long userId);
}
