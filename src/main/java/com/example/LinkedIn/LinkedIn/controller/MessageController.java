package com.example.LinkedIn.LinkedIn.controller;

import com.example.LinkedIn.LinkedIn.dto.AddMessageDTO;
import com.example.LinkedIn.LinkedIn.dto.MessageDTO;
import com.example.LinkedIn.LinkedIn.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/conversations/{conversationId}/messages")
public class MessageController {

    private final MessageService messageService;

    @PostMapping
    public ResponseEntity<MessageDTO> sendMessage(
            @PathVariable Long conversationId,
            @RequestBody @Valid AddMessageDTO addMessageDTO) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(messageService.sendMessage(conversationId, addMessageDTO));
    }

    @GetMapping
    public ResponseEntity<List<MessageDTO>> getMessages(
            @PathVariable Long conversationId) {

        List<MessageDTO> messages = messageService.getMessages(conversationId);
        if (messages.isEmpty())
            return ResponseEntity.noContent().build();

        return ResponseEntity.ok(messages);
    }

    @GetMapping("/unread")
    public ResponseEntity<List<MessageDTO>> getUnreadMessages(
            @PathVariable Long conversationId) {

        List<MessageDTO> messages = messageService.getUnreadMessages(conversationId);
        if (messages.isEmpty())
            return ResponseEntity.noContent().build();

        return ResponseEntity.ok(messages);
    }

    @DeleteMapping("/{messageId}")
    public ResponseEntity<Void> deleteMessage(
            @PathVariable Long conversationId,
            @PathVariable Long messageId) {
        messageService.deleteMessage(messageId);
        return ResponseEntity.noContent().build();
    }

}
