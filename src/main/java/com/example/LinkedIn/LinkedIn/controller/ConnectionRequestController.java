package com.example.LinkedIn.LinkedIn.controller;


import com.example.LinkedIn.LinkedIn.dto.AddConnectionRequestDTO;
import com.example.LinkedIn.LinkedIn.dto.AddUserDTO;
import com.example.LinkedIn.LinkedIn.dto.ConnectionDTO;
import com.example.LinkedIn.LinkedIn.dto.ConnectionRequestDTO;
import com.example.LinkedIn.LinkedIn.entities.Connection;
import com.example.LinkedIn.LinkedIn.service.ConnectionRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/connection-requests")
public class ConnectionRequestController {

    private final ConnectionRequestService connectionRequestService;

    @PostMapping
    public ResponseEntity<ConnectionRequestDTO> sendConnectionRequest(
            @RequestBody @Valid AddConnectionRequestDTO  addConnectionRequestDTO) {

        return ResponseEntity.status(HttpStatus.CREATED).body(connectionRequestService.sendConnectionRequest(addConnectionRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteConnectionRequest(@PathVariable Long id) {
        connectionRequestService.deleteConnectionRequest(id);
        return ResponseEntity.ok("Connection request deleted successfully");
    }

    @PostMapping("/{id}/accept")
    public ResponseEntity<ConnectionDTO> acceptConnectionRequest(
            @PathVariable Long id) {
        return ResponseEntity.ok(connectionRequestService.acceptConnectionRequest(id));

    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<String> rejectConnectionRequest(
            @PathVariable Long id) {
        connectionRequestService.rejectConnectionRequest(id);
        return ResponseEntity.ok("Connection request rejected");
    }

    @GetMapping("/pending/{userId}")
    public ResponseEntity<List<ConnectionRequestDTO>> pendingConnectionRequest(
            @PathVariable Long userId) {

        List<ConnectionRequestDTO> pendingRequests = connectionRequestService.getPendingRequests(userId);
        return ResponseEntity.ok(pendingRequests);
    }
}
