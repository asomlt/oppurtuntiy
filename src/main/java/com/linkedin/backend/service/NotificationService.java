package com.linkedin.backend.service;

import com.linkedin.backend.dto.NotificationResponse;

import java.util.List;

public interface NotificationService {

    void createNotification(Long receiverId, String message);

    List<NotificationResponse> getUserNotifications(Long userId);

    void markAsRead(Long notificationId);
}
