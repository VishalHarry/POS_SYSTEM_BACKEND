package com.authSystem.Service;


import com.authSystem.Dtos.NotificationDto;

import java.util.List;

public interface NotificationService {

    // ➕ Create a new notification
    NotificationDto createNotification(NotificationDto notificationDto);

    // 🔍 Get a notification by ID
    NotificationDto getNotificationById(String notificationId);

    // 📄 Get all notifications
    List<NotificationDto> getAllNotifications();

    // 🔍 Get notifications for a specific recipient
    List<NotificationDto> getNotificationsByRecipient(String recipient);

    // 🔍 Get unread notifications for a recipient
    List<NotificationDto> getUnreadNotifications(String recipient);

    // 🔄 Mark a notification as read
    NotificationDto markAsRead(String notificationId);

    // 🗑️ Delete a notification
    void deleteNotification(String notificationId);

    // 🔍 Get notifications by type (LOW_STOCK, SECURITY, DAILY_SUMMARY, etc.)
    List<NotificationDto> getNotificationsByType(String type);
}
