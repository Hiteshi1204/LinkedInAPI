package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.NotificationDTO;
import com.example.LinkedIn.LinkedIn.entities.Notification;
import com.example.LinkedIn.LinkedIn.repository.NotificationRepo;
import com.example.LinkedIn.LinkedIn.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepo notificationRepo;
    private final ModelMapper modelMapper;


    @Override
    public List<NotificationDTO> getNotificationsByUser(Long userId) {
        return notificationRepo.findByUserId(userId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public List<NotificationDTO> getUnreadNotifications(Long userId) {
        return notificationRepo.findByUserIdAndIsReadFalse(userId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public NotificationDTO markAsRead(Long id) {
        Notification notification = notificationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Notification not found with id: " + id));
        notification.setIsRead(true);
        return mapToDTO(notificationRepo.save(notification));
    }

    @Override
    public void markAllAsRead(Long userId) {
        List<Notification> unread = notificationRepo.findByUserIdAndIsReadFalse(userId);
        unread.forEach(n -> n.setIsRead(true));
        notificationRepo.saveAll(unread);
    }

    @Override
    public void deleteNotification(Long id) {
        notificationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Notification not found with id: " + id));
        notificationRepo.deleteById(id);
    }

    private NotificationDTO mapToDTO(Notification notification) {
        return NotificationDTO.builder()
                .id(notification.getId())
                .userId(notification.getUserId())
                .type(notification.getType())
                .message(notification.getMessage())
                .isRead(notification.getIsRead())
                .createdAt(notification.getCreatedAt())
                .build();
    }

}
