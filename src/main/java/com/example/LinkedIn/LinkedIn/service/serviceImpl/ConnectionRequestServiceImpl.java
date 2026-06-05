package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.AddConnectionRequestDTO;
import com.example.LinkedIn.LinkedIn.dto.ConnectionDTO;
import com.example.LinkedIn.LinkedIn.dto.ConnectionRequestDTO;
import com.example.LinkedIn.LinkedIn.entities.Connection;
import com.example.LinkedIn.LinkedIn.entities.ConnectionRequest;
import com.example.LinkedIn.LinkedIn.entities.Notification;
import com.example.LinkedIn.LinkedIn.enums.NotificationType;
import com.example.LinkedIn.LinkedIn.exception.ResourceNotFoundException;
import com.example.LinkedIn.LinkedIn.repository.ConnectionRepo;
import com.example.LinkedIn.LinkedIn.repository.ConnectionRequestRepo;
import com.example.LinkedIn.LinkedIn.repository.NotificationRepo;
import com.example.LinkedIn.LinkedIn.service.ConnectionRequestService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.example.LinkedIn.LinkedIn.enums.Status;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConnectionRequestServiceImpl implements ConnectionRequestService {

    private final ConnectionRequestRepo connectionRequestRepo;
    private final ConnectionRepo connectionRepo;
    private final ModelMapper modelMapper;
    private final NotificationRepo notificationRepo;


    @Override
    public ConnectionRequestDTO sendConnectionRequest(AddConnectionRequestDTO addConnectionRequestDTO) {

        boolean alreadyExists = connectionRequestRepo.existsBySenderIdAndReceiverId(
                addConnectionRequestDTO.getSenderId(),
                addConnectionRequestDTO.getReceiverId()
        );

        if (alreadyExists) {
            throw new RuntimeException("Connection request already sent");
        }

        ConnectionRequest connectionRequest = modelMapper.map(addConnectionRequestDTO, ConnectionRequest.class);

        connectionRequest.setStatus(Status.PENDING);
        connectionRequest.setCreatedAt(LocalDateTime.now());

        ConnectionRequest saved = connectionRequestRepo.save(connectionRequest);

        notificationRepo.save(Notification.builder()
                .userId(saved.getReceiverId())
                .type(NotificationType.CONNECTION)
                .message("You have a new connection request")
                .build());
        return modelMapper.map(saved, ConnectionRequestDTO.class);
    }

    @Override
    public void deleteConnectionRequest(Long id) {
        ConnectionRequest connectionRequest = connectionRequestRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Connection request not found"));

        connectionRequestRepo.delete(connectionRequest);
    }



    @Override
    public ConnectionDTO acceptConnectionRequest(Long id) {
        ConnectionRequest connectionRequest = connectionRequestRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Connection request not found"));

        if  (connectionRequest.getStatus().equals(Status.ACCEPTED)) {
            throw new RuntimeException("Connection request already accepted");
        }

        connectionRequest.setStatus(Status.ACCEPTED);
        connectionRequestRepo.save(connectionRequest);

        Connection connection = new Connection();
        connection.setUser1Id(connectionRequest.getSenderId());
        connection.setUser2Id(connectionRequest.getReceiverId());
        connection.setCreatedAt(LocalDateTime.now());
        Connection saved = connectionRepo.save(connection);

        notificationRepo.save(Notification.builder()
                .userId(connectionRequest.getSenderId())
                .type(NotificationType.CONNECTION)
                .message("Your connection request has been accepted")
                .build());

        return modelMapper.map(saved, ConnectionDTO.class);
    }

    @Override
    public void rejectConnectionRequest(Long id) {
        ConnectionRequest connectionRequest = connectionRequestRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Connection request not found"));

        if (connectionRequest.getStatus().equals(Status.REJECTED)) {
            throw new RuntimeException("Connection request is already " + connectionRequest.getStatus());
        }

        connectionRequest.setStatus(Status.REJECTED);
        connectionRequestRepo.save(connectionRequest);
    }

    @Override
    public List<ConnectionRequestDTO> getPendingRequests(Long userId) {
        List<ConnectionRequest> pendingRequests = connectionRequestRepo
                .findByReceiverIdAndStatus(userId, Status.PENDING);

        return pendingRequests.stream()
                .map(request -> modelMapper.map(request, ConnectionRequestDTO.class))
                .collect(Collectors.toList());
    }
}
