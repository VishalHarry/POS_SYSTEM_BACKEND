package com.authSystem.Service;



import com.authSystem.Dtos.AlertLogDto;

import java.util.List;

public interface AlertLogService {

    // ➕ Create a new alert log
    AlertLogDto createAlertLog(AlertLogDto alertLogDto);

    // 🔍 Get alert log by ID
    AlertLogDto getAlertLogById(String alertLogId);

    // 📄 Get all alert logs
    List<AlertLogDto> getAllAlertLogs();

    // 🔍 Get alert logs for a specific notification
    List<AlertLogDto> getLogsByNotification(String notificationId);

    // 🔍 Get alert logs by status (PENDING, SENT, FAILED)
    List<AlertLogDto> getLogsByStatus(String status);

    // 🗑️ Delete an alert log
    void deleteAlertLog(String alertLogId);
}
