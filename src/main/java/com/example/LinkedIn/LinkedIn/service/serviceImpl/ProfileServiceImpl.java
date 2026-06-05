package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.AddProfileDTO;
import com.example.LinkedIn.LinkedIn.dto.ProfileDTO;
import com.example.LinkedIn.LinkedIn.dto.UserDTO;
import com.example.LinkedIn.LinkedIn.entities.Profile;
import com.example.LinkedIn.LinkedIn.entities.User;
import com.example.LinkedIn.LinkedIn.exception.ResourceNotFoundException;
import com.example.LinkedIn.LinkedIn.repository.ProfileRepo;
import com.example.LinkedIn.LinkedIn.repository.UserRepo;
import com.example.LinkedIn.LinkedIn.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepo profileRepo;
    private final UserRepo userRepo;
    private final ModelMapper modelMapper;


    @Override
    public ProfileDTO addNewProfile(Long userId, AddProfileDTO addProfileDTO) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Profile newProfile = modelMapper.map(addProfileDTO, Profile.class);
        newProfile.setUser(user);
        newProfile.setCreatedAt(LocalDateTime.now());
        Profile createdProfile = profileRepo.save(newProfile);

        return modelMapper.map(createdProfile, ProfileDTO.class);
    }

    @Override
    public ProfileDTO patchProfile(Long userId, Map<String, Object> updates) {
        Profile existingProfile = profileRepo.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Profile not found for user: " + userId));

        updates.forEach((key, value) -> {
            switch (key) {
                case "bio"      -> existingProfile.setBio((String) value);
                case "location" -> existingProfile.setLocation((String) value);
            }
        });

        existingProfile.setUpdatedAt(LocalDateTime.now());
        return modelMapper.map(profileRepo.save(existingProfile), ProfileDTO.class);
    }

    @Override
    public ProfileDTO getUserProfile(Long userId) {
        Profile profile = profileRepo.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Profile not found for user: " + userId ));

        return modelMapper.map(profile, ProfileDTO.class);
    }

    @Override
    public void deleteProfileById(Long profileId) {
        Profile profile = profileRepo.findById(profileId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found for user: " + profileId ));
        profileRepo.delete(profile);
    }


}
