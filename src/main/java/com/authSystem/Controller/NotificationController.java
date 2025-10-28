package com.authSystem.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.authSystem.Dtos.NotificationDto;
import com.authSystem.Service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // ➕ Create a new notification (Admin/Manager)
    @PostMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<NotificationDto> createNotification(@RequestBody NotificationDto dto) {
        NotificationDto created = notificationService.createNotification(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // 🔍 Get a notification by ID (Admin/Manager)
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<NotificationDto> getNotificationById(@PathVariable("id") String id) {
        NotificationDto notification = notificationService.getNotificationById(id);
        return ResponseEntity.ok(notification);
    }

    // 📄 Get all notifications (Admin/Manager)
    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<List<NotificationDto>> getAllNotifications() {
        List<NotificationDto> notifications = notificationService.getAllNotifications();
        return ResponseEntity.ok(notifications);
    }

    // 🔍 Get notifications for a specific recipient (Admin/Manager)
    @GetMapping("/recipient/{recipient}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<List<NotificationDto>> getNotificationsByRecipient(@PathVariable("recipient") String recipient) {
        List<NotificationDto> notifications = notificationService.getNotificationsByRecipient(recipient);
        return ResponseEntity.ok(notifications);
    }

    // 🔍 Get unread notifications for a recipient (Admin/Manager)
    @GetMapping("/recipient/{recipient}/unread")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<List<NotificationDto>> getUnreadNotifications(@PathVariable("recipient") String recipient) {
        List<NotificationDto> unread = notificationService.getUnreadNotifications(recipient);
        return ResponseEntity.ok(unread);
    }

    // 🔄 Mark a notification as read (Admin/Manager)
    @PutMapping("/{id}/read")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<NotificationDto> markAsRead(@PathVariable("id") String id) {
        NotificationDto updated = notificationService.markAsRead(id);
        return ResponseEntity.ok(updated);
    }

    // 🗑️ Delete a notification (Admin/Manager)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<String> deleteNotification(@PathVariable("id") String id) {
        notificationService.deleteNotification(id);
        return new ResponseEntity<>("Notification deleted successfully!", HttpStatus.OK);
    }

    // 🔍 Get notifications by type (Admin/Manager)
    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<List<NotificationDto>> getNotificationsByType(@PathVariable("type") String type) {
        List<NotificationDto> notifications = notificationService.getNotificationsByType(type);
        return ResponseEntity.ok(notifications);
    }
}
