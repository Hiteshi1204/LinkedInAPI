package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.exception.ResourceNotFoundException;
import org.modelmapper.ModelMapper;
import com.example.LinkedIn.LinkedIn.dto.AddUserDTO;
import com.example.LinkedIn.LinkedIn.dto.UserDTO;
import com.example.LinkedIn.LinkedIn.entities.User;
import com.example.LinkedIn.LinkedIn.repository.UserRepo;
import com.example.LinkedIn.LinkedIn.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final ModelMapper modelMapper;


    @Override
    public UserDTO addNewUser(AddUserDTO addUserDTO) {
        User newUser = modelMapper.map(addUserDTO, User.class);
        newUser.setCreatedAt(LocalDateTime.now());
        User savedUser = userRepo.save(newUser);
        return modelMapper.map(savedUser, UserDTO.class);


    }

    @Override
    public UserDTO updatedUser(Long userId, UserDTO userDTO) {

        userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        User updatedUser = modelMapper.map(userDTO, User.class);
        updatedUser.setId(userId);
        User savedUser = userRepo.save(updatedUser);

        return modelMapper.map(savedUser, UserDTO.class);
    }

    @Override
    public void deleteUser(Long userId) {

        userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        userRepo.deleteById(userId);
    }
}
