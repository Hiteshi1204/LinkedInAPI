package com.example.LinkedIn.LinkedIn.controller;


import com.example.LinkedIn.LinkedIn.dto.ProfileDTO;
import com.example.LinkedIn.LinkedIn.dto.AddProfileDTO;
import com.example.LinkedIn.LinkedIn.dto.UserDTO;
import com.example.LinkedIn.LinkedIn.service.ProfileService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/profiles")
public class ProfileController {

    private final ProfileService profileService;

    @PostMapping("/{userId}")
    public ResponseEntity<ProfileDTO> createProfile(
            @PathVariable Long userId,
            @RequestBody @Valid AddProfileDTO addProfileDTO) {

        return ResponseEntity.status(HttpStatus.CREATED).body(profileService.addNewProfile(userId,addProfileDTO));
    }

    @PatchMapping("/users/{userId}")
    public ResponseEntity<ProfileDTO> patchProfile(
            @PathVariable Long userId,
            @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(profileService.patchProfile(userId, updates));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ProfileDTO> getProfile(
            @PathVariable Long userId) {
        return ResponseEntity.ok(profileService.getUserProfile(userId));
    }

    @DeleteMapping("/{profileId}")
    public ResponseEntity<String> deleteProfile(@PathVariable Long profileId) {
        profileService.deleteProfileById(profileId);
        return ResponseEntity.ok("Profile deleted successfully");
    }


}
