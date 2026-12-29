package com.routepulse.notificationservice.repository;
import com.routepulse.notificationservice.entity.NotificationLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface NotificationRepository extends JpaRepository<NotificationLog, Long> {
    List<NotificationLog> findByUserIdOrderBySentAtDesc(Long userId);
}
