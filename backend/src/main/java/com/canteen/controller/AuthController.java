package com.canteen.controller;

import com.canteen.dto.AuthRequest;
import com.canteen.dto.AuthResponse;
import com.canteen.dto.PasswordResetConfirm;
import com.canteen.dto.PasswordResetRequest;
import com.canteen.dto.RegisterRequest;
import com.canteen.entity.enums.UserRole;
import com.canteen.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.authenticate(request));
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request, UserRole.STUDENT));
    }

    @PostMapping("/register/staff")
    public ResponseEntity<AuthResponse> registerStaff(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request, UserRole.STAFF));
    }

    @PostMapping("/password/reset/request")
    public ResponseEntity<Void> requestPasswordReset(@Valid @RequestBody PasswordResetRequest request) {
        authService.requestPasswordReset(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/password/reset/confirm")
    public ResponseEntity<Void> resetPassword(@Valid @RequestBody PasswordResetConfirm confirm) {
        authService.resetPassword(confirm);
        return ResponseEntity.ok().build();
    }
}
