package com.authSystem.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String notificationId;

    private String message;        // Notification message
    private String type;           // e.g., LOW_STOCK, SECURITY, EXPIRY
    private boolean readStatus;    // true if read, false if unread
    private String recipient;      // Admin, Manager, or specific user
    private LocalDateTime createdDate;
}
