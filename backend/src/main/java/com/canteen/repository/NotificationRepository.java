package com.canteen.repository;

import com.canteen.entity.Notification;
import com.canteen.entity.enums.NotificationChannel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserId(Long userId);

    List<Notification> findByChannelAndSent(NotificationChannel channel, Boolean sent);
}
