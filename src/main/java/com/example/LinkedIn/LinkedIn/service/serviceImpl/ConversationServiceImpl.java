package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.AddConversationDTO;
import com.example.LinkedIn.LinkedIn.dto.ConversationDTO;
import com.example.LinkedIn.LinkedIn.entities.Conversation;
import com.example.LinkedIn.LinkedIn.repository.ConversationRepo;
import com.example.LinkedIn.LinkedIn.service.ConversationService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConversationServiceImpl implements ConversationService {

    private final ConversationRepo conversationRepo;
    private final ModelMapper modelMapper;

    @Override
    public ConversationDTO startConversation(AddConversationDTO addConversationDTO) {
        Conversation conversation = Conversation.builder()
                .user1Id(addConversationDTO.getUser1Id())
                .user2Id(addConversationDTO.getUser2Id())
                .build();
        Conversation saved = conversationRepo.save(conversation);
        return mapToDTO(saved);
    }

    @Override
    public List<ConversationDTO> getMyConversations(Long userId) {
        return conversationRepo.findByUser1IdOrUser2Id(userId, userId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public ConversationDTO getConversationById(Long conversationId) {
        Conversation conversation = conversationRepo.findById(conversationId)
                .orElseThrow(() -> new RuntimeException(
                        "Conversation not found with id: " + conversationId));
        return mapToDTO(conversation);
    }

    @Override
    public void deleteConversation(Long conversationId) {
        conversationRepo.findById(conversationId)
                .orElseThrow(() -> new RuntimeException(
                        "Conversation not found with id: " + conversationId));

        conversationRepo.deleteById(conversationId);
    }


    private ConversationDTO mapToDTO(Conversation conversation) {
        return ConversationDTO.builder()
                .id(conversation.getId())
                .user1Id(conversation.getUser1Id())
                .user2Id(conversation.getUser2Id())
                .createdAt(conversation.getCreatedAt())
                .messages(List.of())
                .build();
    }
}
