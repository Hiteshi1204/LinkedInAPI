package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.AddConnectionRequestDTO;
import com.example.LinkedIn.LinkedIn.dto.ConnectionDTO;
import com.example.LinkedIn.LinkedIn.dto.ConnectionRequestDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface ConnectionRequestService {

    ConnectionDTO acceptConnectionRequest(Long id);

    ConnectionRequestDTO sendConnectionRequest(@Valid AddConnectionRequestDTO addConnectionRequestDTO);

    void deleteConnectionRequest(Long id);

    void rejectConnectionRequest(Long id);

    List<ConnectionRequestDTO> getPendingRequests(Long userId);
}
