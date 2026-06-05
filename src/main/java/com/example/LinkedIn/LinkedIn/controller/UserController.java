package com.example.LinkedIn.LinkedIn.controller;

import com.example.LinkedIn.LinkedIn.dto.AddUserDTO;
import com.example.LinkedIn.LinkedIn.dto.UserDTO;
import com.example.LinkedIn.LinkedIn.entities.User;
import com.example.LinkedIn.LinkedIn.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserDTO> addUser(
            @RequestBody @Valid AddUserDTO addUserDTO) {

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.addNewUser(addUserDTO));
    }

    @PatchMapping("/{userId}")
    public ResponseEntity<UserDTO> updateUser(
            @PathVariable Long userId,
            @RequestBody @Valid UserDTO userDTO) {

        return ResponseEntity.ok(userService.updatedUser(userId, userDTO));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long userId) {

        userService.deleteUser(userId);
        return ResponseEntity.ok("User deleted successfully");
    }

}
