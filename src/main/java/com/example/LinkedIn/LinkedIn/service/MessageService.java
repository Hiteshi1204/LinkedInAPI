package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.AddMessageDTO;
import com.example.LinkedIn.LinkedIn.dto.MessageDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface MessageService {
    MessageDTO sendMessage(Long conversationId, @Valid AddMessageDTO addMessageDTO);

    List<MessageDTO> getMessages(Long conversationId);

    List<MessageDTO> getUnreadMessages(Long conversationId);

    void deleteMessage(Long messageId);
}
