package com.authSystem.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.authSystem.Entity.AlertLog;
import com.authSystem.Entity.Notification;

import java.util.List;

@Repository
public interface AlertLogRepo extends JpaRepository<AlertLog, String> {

    // 🔍 Get all alert logs for a specific notification
    List<AlertLog> findByNotification(Notification notification);

    // 🔍 Get alert logs by status
    List<AlertLog> findByStatus(String status);
}
