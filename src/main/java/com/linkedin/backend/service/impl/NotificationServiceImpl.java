package com.linkedin.backend.service.impl;

import com.linkedin.backend.dto.NotificationResponse;
import com.linkedin.backend.entity.Notification;
import com.linkedin.backend.entity.UserProfile;
import com.linkedin.backend.repository.NotificationRepository;
import com.linkedin.backend.repository.UserProfileRepository;
import com.linkedin.backend.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Override
    public void createNotification(Long receiverId, String message) {
        UserProfile receiver = userProfileRepository.findById(receiverId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Notification notification = new Notification();
        notification.setReceiver(receiver);
        notification.setMessage(message);
        notification.setReadStatus(false);
        notification.setCreatedAt(LocalDateTime.now());

        notificationRepository.save(notification);
    }

    @Override
    public List<NotificationResponse> getUserNotifications(Long userId) {
        List<Notification> list =
                notificationRepository.findByReceiver_Id(userId);

        List<NotificationResponse> res = new ArrayList<>();
        for (Notification n : list) {
            NotificationResponse dto = new NotificationResponse();
            dto.setId(n.getId());
            dto.setMessage(n.getMessage());
            dto.setRead(n.isReadStatus());
            res.add(dto);
        }
        return res;
    }

    @Override
    public void markAsRead(Long notificationId) {
        Notification n = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        n.setReadStatus(true);
        notificationRepository.save(n);
    }
}
