package com.example.LinkedIn.LinkedIn.repository;

import com.example.LinkedIn.LinkedIn.dto.MessageDTO;
import com.example.LinkedIn.LinkedIn.entities.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface MessageRepo extends JpaRepository<Message, Long> {
    List<Message> findByConversationIdOrderByCreatedAtAsc(Long conversationId);

    List<Message> findByConversationIdAndIsReadFalse(Long conversationId);
}
