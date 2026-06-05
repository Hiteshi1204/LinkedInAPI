package com.example.LinkedIn.LinkedIn.repository;

import com.example.LinkedIn.LinkedIn.entities.ConnectionRequest;
import com.example.LinkedIn.LinkedIn.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConnectionRequestRepo extends JpaRepository<ConnectionRequest, Long> {

    boolean existsBySenderIdAndReceiverId(Long senderId, Long receiverId);

    List<ConnectionRequest> findByReceiverIdAndStatus(Long userId, Status status);
}
