package com.authSystem.repos;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.authSystem.Entity.Notification;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotificationRepo extends JpaRepository<Notification, String> {

    // 🔍 Get notifications for a specific recipient
    List<Notification> findByRecipient(String recipient);

 

    // 🔍 Get notifications by type
    List<Notification> findByType(String type);

	
}

