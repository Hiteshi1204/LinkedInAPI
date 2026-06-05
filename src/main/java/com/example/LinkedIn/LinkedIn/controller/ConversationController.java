package com.example.LinkedIn.LinkedIn.controller;

import com.example.LinkedIn.LinkedIn.dto.AddConversationDTO;
import com.example.LinkedIn.LinkedIn.dto.ConversationDTO;
import com.example.LinkedIn.LinkedIn.service.ConversationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/conversations")
@RequiredArgsConstructor
public class ConversationController {

    private final ConversationService conversationService;

    @PostMapping
    public ResponseEntity<ConversationDTO> startConversation(
            @RequestBody @Valid AddConversationDTO addConversationDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(conversationService.startConversation(addConversationDTO));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<ConversationDTO>> getMyConversations(
            @PathVariable Long userId) {
        List<ConversationDTO> conversations = conversationService.getMyConversations(userId);
        if (conversations.isEmpty())
            return ResponseEntity.noContent().build();

        return ResponseEntity.ok(conversations);
    }

    @GetMapping("/{conversationId}")
    public ResponseEntity<ConversationDTO> getConversationById(
            @PathVariable Long conversationId) {
        return ResponseEntity.ok(conversationService.getConversationById(conversationId));
    }

    @DeleteMapping("/{conversationId}")
    public ResponseEntity<Void> deleteConversation(
            @PathVariable Long conversationId) {

        conversationService.deleteConversation(conversationId);
        return ResponseEntity.noContent().build();
    }

}
