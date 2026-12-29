package com.routepulse.notificationservice.repository;
import com.routepulse.notificationservice.model.NotificationLog;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationRepository extends JpaRepository<NotificationLog, Long> {}
