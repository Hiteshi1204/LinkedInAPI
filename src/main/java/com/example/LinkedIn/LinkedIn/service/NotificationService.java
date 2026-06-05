package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.NotificationDTO;
import com.example.LinkedIn.LinkedIn.entities.Notification;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface NotificationService {
    List<NotificationDTO> getNotificationsByUser(Long userId);

    List<NotificationDTO> getUnreadNotifications(Long userId);

    NotificationDTO markAsRead(Long id);

    void markAllAsRead(Long userId);

    void deleteNotification(Long id);
}
