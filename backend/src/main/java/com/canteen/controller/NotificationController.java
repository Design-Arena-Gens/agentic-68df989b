package com.canteen.controller;

import com.canteen.dto.NotificationDto;
import com.canteen.dto.NotificationRequest;
import com.canteen.repository.UserRepository;
import com.canteen.service.NotificationService;
import com.canteen.util.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final UserRepository userRepository;

    public NotificationController(NotificationService notificationService,
                                  UserRepository userRepository) {
        this.notificationService = notificationService;
        this.userRepository = userRepository;
    }

    @GetMapping("/me")
    public ResponseEntity<List<NotificationDto>> myNotifications() {
        String email = SecurityUtils.currentUserEmail();
        Long userId = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"))
                .getId();
        return ResponseEntity.ok(notificationService.listForUser(userId));
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PostMapping
    public ResponseEntity<NotificationDto> send(@Valid @RequestBody NotificationRequest request) {
        return ResponseEntity.ok(notificationService.queueNotification(request));
    }
}
