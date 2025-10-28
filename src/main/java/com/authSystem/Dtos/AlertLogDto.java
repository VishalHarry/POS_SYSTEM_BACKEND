package com.authSystem.Dtos;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlertLogDto {
    private String alertLogId;
    private NotificationDto notification;
    private String notificationId;
    private LocalDateTime sentDate;
    private String status;
}

