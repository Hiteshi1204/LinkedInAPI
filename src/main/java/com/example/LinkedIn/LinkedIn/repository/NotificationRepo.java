package com.example.LinkedIn.LinkedIn.repository;

import com.example.LinkedIn.LinkedIn.dto.NotificationDTO;
import com.example.LinkedIn.LinkedIn.entities.Notification;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface NotificationRepo extends JpaRepository<Notification, Long> {
    List<Notification> findByUserId(Long userId);

    List<Notification> findByUserIdAndIsReadFalse(Long userId);


}
