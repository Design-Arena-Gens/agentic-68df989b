package com.canteen.service;

import com.canteen.dto.NotificationDto;
import com.canteen.dto.NotificationRequest;
import com.canteen.entity.Notification;
import com.canteen.entity.User;
import com.canteen.entity.enums.NotificationChannel;
import com.canteen.mapper.NotificationMapper;
import com.canteen.repository.NotificationRepository;
import com.canteen.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final NotificationMapper notificationMapper;
    private final MailService mailService;

    public NotificationService(NotificationRepository notificationRepository,
                               UserRepository userRepository,
                               NotificationMapper notificationMapper,
                               MailService mailService) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
        this.notificationMapper = notificationMapper;
        this.mailService = mailService;
    }

    @Transactional
    public NotificationDto queueNotification(NotificationRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Notification notification = new Notification();
        notification.setUser(user);
        notification.setSubject(request.getSubject());
        notification.setMessage(request.getMessage());
        notification.setChannel(request.getChannel());
        Notification saved = notificationRepository.save(notification);
        dispatch(saved);
        return notificationMapper.toDto(saved);
    }

    @Transactional
    public void dispatch(Notification notification) {
        if (notification.getChannel() == NotificationChannel.EMAIL && notification.getUser() != null) {
            mailService.sendMail(notification.getUser().getEmail(), notification.getSubject(), notification.getMessage());
        }
        notification.setSent(Boolean.TRUE);
        notification.setSentAt(Instant.now());
    }

    public List<NotificationDto> listForUser(Long userId) {
        return notificationRepository.findByUserId(userId)
                .stream()
                .map(notificationMapper::toDto)
                .collect(Collectors.toList());
    }
}
