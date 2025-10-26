package com.canteen.service;

import com.canteen.dto.AuthRequest;
import com.canteen.dto.AuthResponse;
import com.canteen.dto.PasswordResetConfirm;
import com.canteen.dto.PasswordResetRequest;
import com.canteen.dto.RegisterRequest;
import com.canteen.dto.UserDto;
import com.canteen.entity.User;
import com.canteen.entity.enums.UserRole;
import com.canteen.mapper.UserMapper;
import com.canteen.repository.UserRepository;
import com.canteen.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.UUID;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserMapper userMapper;
    private final MailService mailService;

    public AuthService(AuthenticationManager authenticationManager,
                       UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtTokenProvider jwtTokenProvider,
                       UserMapper userMapper,
                       MailService mailService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
        this.userMapper = userMapper;
        this.mailService = mailService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request, UserRole role) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhone(request.getPhone());
        user.setRole(role);
        userRepository.save(user);
        String token = jwtTokenProvider.generateToken(user.getEmail());
        return new AuthResponse(token, userMapper.toDto(user));
    }

    public AuthResponse authenticate(AuthRequest request) {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (Exception ex) {
            throw new BadCredentialsException("Invalid credentials");
        }
        String token = jwtTokenProvider.generateToken(authentication.getName());
        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new BadCredentialsException("User not found"));
        return new AuthResponse(token, userMapper.toDto(user));
    }

    @Transactional
    public void requestPasswordReset(PasswordResetRequest request) {
        userRepository.findByEmail(request.getEmail()).ifPresent(user -> {
            String token = UUID.randomUUID().toString();
            user.setPasswordResetToken(token);
            mailService.sendMail(user.getEmail(), "Password Reset Request",
                    "Use the following token to reset your password: " + token);
        });
    }

    @Transactional
    public void resetPassword(PasswordResetConfirm confirm) {
        if (!StringUtils.hasText(confirm.getToken())) {
            throw new IllegalArgumentException("Invalid token");
        }
        User user = userRepository.findByPasswordResetToken(confirm.getToken())
                .orElseThrow(() -> new IllegalArgumentException("Invalid token"));
        user.setPassword(passwordEncoder.encode(confirm.getNewPassword()));
        user.setPasswordResetToken(null);
    }
}
