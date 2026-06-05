package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.entities.Connection;
import com.example.LinkedIn.LinkedIn.entities.ConnectionRequest;
import com.example.LinkedIn.LinkedIn.exception.ResourceNotFoundException;
import com.example.LinkedIn.LinkedIn.repository.ConnectionRepo;
import com.example.LinkedIn.LinkedIn.service.ConnectionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConnectionServiceImpl implements ConnectionService {

    private final ConnectionRepo connectionRepo;
    private final ModelMapper modelMapper;

    @Override
    public void removeConnection(Long id) {

        Connection connection = connectionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Connection not found with id: " + id));

        connectionRepo.delete(connection);
    }
}
