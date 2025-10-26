package com.canteen.controller;

import com.canteen.dto.CreateOrderRequest;
import com.canteen.dto.OrderDto;
import com.canteen.repository.UserRepository;
import com.canteen.service.OrderService;
import com.canteen.util.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository;

    public OrderController(OrderService orderService, UserRepository userRepository) {
        this.orderService = orderService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<OrderDto> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        String email = SecurityUtils.currentUserEmail();
        Long userId = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"))
                .getId();
        return ResponseEntity.ok(orderService.createOrder(userId, request));
    }

    @GetMapping("/me")
    public ResponseEntity<List<OrderDto>> myOrders() {
        String email = SecurityUtils.currentUserEmail();
        Long userId = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"))
                .getId();
        return ResponseEntity.ok(orderService.listOrdersForUser(userId));
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @GetMapping("/{userId}")
    public ResponseEntity<List<OrderDto>> ordersByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.listOrdersForUser(userId));
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @GetMapping
    public ResponseEntity<List<OrderDto>> allOrders() {
        return ResponseEntity.ok(orderService.listAllOrders());
    }
}
