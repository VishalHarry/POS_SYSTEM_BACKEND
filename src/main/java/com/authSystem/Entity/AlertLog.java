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
public class AlertLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String alertLogId;

    @ManyToOne
    @JoinColumn(name = "notification_id", nullable = false)
    private Notification notification;

    private LocalDateTime sentDate;  // When the notification was sent
    private String status;           // SENT, FAILED, PENDING
}
