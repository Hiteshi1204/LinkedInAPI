package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.AddMessageDTO;
import com.example.LinkedIn.LinkedIn.dto.MessageDTO;
import com.example.LinkedIn.LinkedIn.entities.Conversation;
import com.example.LinkedIn.LinkedIn.entities.Message;
import com.example.LinkedIn.LinkedIn.repository.ConversationRepo;
import com.example.LinkedIn.LinkedIn.repository.MessageRepo;
import com.example.LinkedIn.LinkedIn.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final MessageRepo messageRepo;
    private final ModelMapper modelMapper;
    private final ConversationRepo conversationRepo;

    @Override
    public MessageDTO sendMessage(Long conversationId, AddMessageDTO addMessageDTO) {
        Conversation conversation = conversationRepo.findById(conversationId)
                .orElseThrow(() -> new RuntimeException(
                        "Conversation not found with id: " + conversationId));

        Message message = Message.builder()
                .conversation(conversation)
                .senderId(addMessageDTO.getSenderId())
                .content(addMessageDTO.getContent())
                .isRead(false)
                .build();

        Message saved = messageRepo.save(message);
        return mapToDTO(saved);

    }

    @Override
    public List<MessageDTO> getMessages(Long conversationId) {
        return messageRepo.findByConversationIdOrderByCreatedAtAsc(conversationId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public List<MessageDTO> getUnreadMessages(Long conversationId) {
        return messageRepo.findByConversationIdAndIsReadFalse(conversationId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public void deleteMessage(Long messageId) {
        messageRepo.findById(messageId)
                .orElseThrow(() -> new RuntimeException(
                        "Message not found with id: " + messageId));
        messageRepo.deleteById(messageId);
    }

    private MessageDTO mapToDTO(Message message) {
        return MessageDTO.builder()
                .id(message.getId())
                .conversationId(message.getConversation().getId())
                .senderId(message.getSenderId())
                .content(message.getContent())
                .isRead(message.getIsRead())
                .createdAt(message.getCreatedAt())
                .build();
    }
}
