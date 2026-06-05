package com.example.LinkedIn.LinkedIn.repository;

import com.example.LinkedIn.LinkedIn.entities.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface ConversationRepo extends JpaRepository<Conversation, Long> {
    List<Conversation> findByUser1IdOrUser2Id(Long userId, Long userId1);
}
