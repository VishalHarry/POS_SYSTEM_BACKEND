package com.authSystem.ServiceImp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.authSystem.Dtos.AlertLogDto;
import com.authSystem.Entity.AlertLog;
import com.authSystem.Entity.Notification;
import com.authSystem.Exceptions.AlertLogNotFoundException;
import com.authSystem.Exceptions.NotificationNotFoundException;
import com.authSystem.Service.AlertLogService;
import com.authSystem.repos.AlertLogRepo;
import com.authSystem.repos.NotificationRepo;

@Service
public class AlertLogServiceImp implements AlertLogService {

    @Autowired
    private AlertLogRepo alertLogRepo;

    @Autowired
    private NotificationRepo notificationRepo;

    @Autowired
    private ModelMapper modelMapper;

    // ➕ Create a new alert log
    @Override
    public AlertLogDto createAlertLog(AlertLogDto alertLogDto) {
        Notification notification = notificationRepo.findById(alertLogDto.getNotificationId())
                .orElseThrow(() -> new NotificationNotFoundException(alertLogDto.getNotificationId()));

        AlertLog alertLog = modelMapper.map(alertLogDto, AlertLog.class);
        alertLog.setNotification(notification);
     

        AlertLog saved = alertLogRepo.save(alertLog);
        return modelMapper.map(saved, AlertLogDto.class);
    }

    // 🔍 Get alert log by ID
    @Override
    public AlertLogDto getAlertLogById(String alertLogId) {
        AlertLog alertLog = alertLogRepo.findById(alertLogId)
                .orElseThrow(() -> new AlertLogNotFoundException(alertLogId));
        return modelMapper.map(alertLog, AlertLogDto.class);
    }

    // 📄 Get all alert logs
    @Override
    public List<AlertLogDto> getAllAlertLogs() {
        return alertLogRepo.findAll().stream()
                .map(alertLog -> modelMapper.map(alertLog, AlertLogDto.class))
                .collect(Collectors.toList());
    }

    // 🔍 Get alert logs for a specific notification
    @Override
    public List<AlertLogDto> getLogsByNotification(String notificationId) {
        Notification notification = notificationRepo.findById(notificationId)
                .orElseThrow(() -> new NotificationNotFoundException(notificationId));
        return alertLogRepo.findByNotification(notification).stream()
                .map(alertLog -> modelMapper.map(alertLog, AlertLogDto.class))
                .collect(Collectors.toList());
    }

    // 🔍 Get alert logs by status
    @Override
    public List<AlertLogDto> getLogsByStatus(String status) {
        return alertLogRepo.findByStatus(status).stream()
                .map(alertLog -> modelMapper.map(alertLog, AlertLogDto.class))
                .collect(Collectors.toList());
    }

    // 🗑️ Delete an alert log
    @Override
    public void deleteAlertLog(String alertLogId) {
        AlertLog alertLog = alertLogRepo.findById(alertLogId)
                .orElseThrow(() -> new AlertLogNotFoundException(alertLogId));
        alertLogRepo.delete(alertLog);
    }
}
