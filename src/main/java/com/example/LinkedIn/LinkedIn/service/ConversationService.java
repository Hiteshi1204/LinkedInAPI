package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.AddConversationDTO;
import com.example.LinkedIn.LinkedIn.dto.ConversationDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface ConversationService {
    ConversationDTO startConversation(@Valid AddConversationDTO addConversationDTO);

    List<ConversationDTO> getMyConversations(Long userId);

    ConversationDTO getConversationById(Long conversationId);

    void deleteConversation(Long conversationId);
}
