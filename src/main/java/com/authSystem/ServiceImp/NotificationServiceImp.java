package com.authSystem.ServiceImp;

import com.authSystem.Service.NotificationService;


import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.authSystem.Dtos.NotificationDto;
import com.authSystem.Entity.Notification;
import com.authSystem.Exceptions.NotificationNotFoundException;
import com.authSystem.Service.NotificationService;
import com.authSystem.repos.NotificationRepo;

@Service
public class NotificationServiceImp implements NotificationService {

    @Autowired
    private NotificationRepo notificationRepo;

    @Autowired
    private ModelMapper modelMapper;

    // ➕ Create a new notification
    @Override
    public NotificationDto createNotification(NotificationDto notificationDto) {
        Notification notification = modelMapper.map(notificationDto, Notification.class);
        notification.setCreatedDate(LocalDateTime.now());
        Notification saved = notificationRepo.save(notification);
        return modelMapper.map(saved, NotificationDto.class);
    }

    // 🔍 Get notification by ID
    @Override
    public NotificationDto getNotificationById(String notificationId) {
        Notification notification = notificationRepo.findById(notificationId)
                .orElseThrow(() -> new NotificationNotFoundException(notificationId));
        return modelMapper.map(notification, NotificationDto.class);
    }

    // 📄 Get all notifications
    @Override
    public List<NotificationDto> getAllNotifications() {
        return notificationRepo.findAll().stream()
                .map(notification -> modelMapper.map(notification, NotificationDto.class))
                .collect(Collectors.toList());
    }

    // 🔍 Get notifications for a recipient
    @Override
    public List<NotificationDto> getNotificationsByRecipient(String recipient) {
        return notificationRepo.findByRecipient(recipient).stream()
                .map(notification -> modelMapper.map(notification, NotificationDto.class))
                .collect(Collectors.toList());
    }

    // 🔍 Get unread notifications
    @Override
    public List<NotificationDto> getUnreadNotifications(String recipient) {
        return notificationRepo.findByRecipient(recipient).stream()
                .map(notification -> modelMapper.map(notification, NotificationDto.class))
                .collect(Collectors.toList());
    }

    // 🔄 Mark a notification as read
    @Override
    public NotificationDto markAsRead(String notificationId) {
        Notification notification = notificationRepo.findById(notificationId)
                .orElseThrow(() -> new NotificationNotFoundException(notificationId));
        notification.setReadStatus(true);
        Notification updated = notificationRepo.save(notification);
        return modelMapper.map(updated, NotificationDto.class);
    }

    // 🗑️ Delete notification
    @Override
    public void deleteNotification(String notificationId) {
        Notification notification = notificationRepo.findById(notificationId)
                .orElseThrow(() -> new NotificationNotFoundException(notificationId));
        notificationRepo.delete(notification);
    }

    // 🔍 Get notifications by type
    @Override
    public List<NotificationDto> getNotificationsByType(String type) {
        return notificationRepo.findByType(type).stream()
                .map(notification -> modelMapper.map(notification, NotificationDto.class))
                .collect(Collectors.toList());
    }
}
