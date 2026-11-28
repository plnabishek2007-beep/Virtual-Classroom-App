package com.virtualclass.repository;
import com.virtualclass.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface NotificationRepository extends JpaRepository<Notification,Long> {
 List<Notification> findTop20ByUserOrderByCreatedAtDesc(User user);
 long countByUserAndReadStatusFalse(User user);
}
