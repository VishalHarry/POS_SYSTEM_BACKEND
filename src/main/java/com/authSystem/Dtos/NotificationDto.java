package com.authSystem.Dtos;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationDto {
    private String notificationId;
    private String message;
    private String type;
    private boolean readStatus;
    private String recipient;
    private LocalDateTime createdDate;
}
