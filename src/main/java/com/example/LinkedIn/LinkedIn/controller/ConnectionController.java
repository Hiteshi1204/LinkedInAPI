package com.example.LinkedIn.LinkedIn.controller;


import com.example.LinkedIn.LinkedIn.service.ConnectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/connections")
public class ConnectionController {

    private final ConnectionService connectionService;

    @DeleteMapping("/{id}")
    public ResponseEntity<String> removeConnection(
            @PathVariable Long id
    ) {
        connectionService.removeConnection(id);
        return ResponseEntity.ok("Connection removed successfully");
    }
}
