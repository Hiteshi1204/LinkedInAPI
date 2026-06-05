package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.AddProfileDTO;
import com.example.LinkedIn.LinkedIn.dto.ProfileDTO;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.Map;


public interface ProfileService {
    ProfileDTO addNewProfile(Long userId, @Valid AddProfileDTO addProfileDTO);


    ProfileDTO patchProfile(Long userId, Map<String, Object> updates);

    ProfileDTO getUserProfile(Long userId);

    void deleteProfileById(Long profileId);
}
