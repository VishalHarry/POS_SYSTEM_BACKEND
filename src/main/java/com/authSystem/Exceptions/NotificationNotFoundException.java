package com.authSystem.Exceptions;


public class NotificationNotFoundException extends RuntimeException {
    public NotificationNotFoundException(String notificationId) {
        super("Notification not found with ID: " + notificationId);
    }
}
