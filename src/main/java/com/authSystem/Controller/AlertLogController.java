package com.authSystem.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.authSystem.Dtos.AlertLogDto;
import com.authSystem.Service.AlertLogService;

@RestController
@RequestMapping("/api/alerts")
public class AlertLogController {

    @Autowired
    private AlertLogService alertLogService;

    // ➕ Create a new alert log (Admin/Manager)
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<AlertLogDto> createAlertLog(@RequestBody AlertLogDto dto) {
        AlertLogDto created = alertLogService.createAlertLog(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // 🔍 Get an alert log by ID (Admin/Manager)
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<AlertLogDto> getAlertLogById(@PathVariable("id") String id) {
        AlertLogDto alertLog = alertLogService.getAlertLogById(id);
        return ResponseEntity.ok(alertLog);
    }

    // 📄 Get all alert logs (Admin/Manager)
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<List<AlertLogDto>> getAllAlertLogs() {
        List<AlertLogDto> logs = alertLogService.getAllAlertLogs();
        return ResponseEntity.ok(logs);
    }

    // 🔍 Get alert logs for a specific notification (Admin/Manager)
    @GetMapping("/notification/{notificationId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<List<AlertLogDto>> getLogsByNotification(@PathVariable("notificationId") String notificationId) {
        List<AlertLogDto> logs = alertLogService.getLogsByNotification(notificationId);
        return ResponseEntity.ok(logs);
    }

    // 🔍 Get alert logs by status (PENDING, SENT, FAILED) (Admin/Manager)
    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<List<AlertLogDto>> getLogsByStatus(@PathVariable("status") String status) {
        List<AlertLogDto> logs = alertLogService.getLogsByStatus(status);
        return ResponseEntity.ok(logs);
    }

    // 🗑️ Delete an alert log (Admin/Manager)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<String> deleteAlertLog(@PathVariable("id") String id) {
        alertLogService.deleteAlertLog(id);
        return new ResponseEntity<>("Alert log deleted successfully!", HttpStatus.OK);
    }
}

