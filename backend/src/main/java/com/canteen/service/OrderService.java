package com.canteen.service;

import com.canteen.dto.CreateOrderRequest;
import com.canteen.dto.OrderDto;
import com.canteen.dto.OrderStatusUpdateRequest;
import com.canteen.entity.CanteenOrder;
import com.canteen.entity.MenuItem;
import com.canteen.entity.OrderItem;
import com.canteen.entity.User;
import com.canteen.entity.enums.OrderStatus;
import com.canteen.mapper.OrderMapper;
import com.canteen.repository.CanteenOrderRepository;
import com.canteen.repository.MenuItemRepository;
import com.canteen.repository.UserRepository;
import com.canteen.service.factory.NotificationFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final CanteenOrderRepository orderRepository;
    private final MenuItemRepository menuItemRepository;
    private final UserRepository userRepository;
    private final OrderMapper orderMapper;
    private final NotificationService notificationService;

    public OrderService(CanteenOrderRepository orderRepository,
                        MenuItemRepository menuItemRepository,
                        UserRepository userRepository,
                        OrderMapper orderMapper,
                        NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.menuItemRepository = menuItemRepository;
        this.userRepository = userRepository;
        this.orderMapper = orderMapper;
        this.notificationService = notificationService;
    }

    @Transactional
    public OrderDto createOrder(Long userId, CreateOrderRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        CanteenOrder order = new CanteenOrder();
        order.setUser(user);
        order.setSpecialInstructions(request.getSpecialInstructions());
        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        int totalPrep = 0;
        for (CreateOrderRequest.Item itemRequest : request.getItems()) {
            MenuItem menuItem = menuItemRepository.findById(itemRequest.getMenuItemId())
                    .orElseThrow(() -> new IllegalArgumentException("Menu item not found"));
            if (!Boolean.TRUE.equals(menuItem.getAvailable())) {
                throw new IllegalStateException(menuItem.getName() + " is currently unavailable");
            }
            OrderItem orderItem = new OrderItem();
            orderItem.setMenuItem(menuItem);
            orderItem.setOrder(order);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setUnitPrice(menuItem.getPrice());
            BigDecimal subTotal = menuItem.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            orderItem.setSubTotal(subTotal);
            total = total.add(subTotal);
            totalPrep += menuItem.getPreparationTimeMinutes();
            items.add(orderItem);
        }
        order.setItems(items);
        order.setTotalAmount(total);
        int averagePrep = request.getItems().isEmpty() ? 10 : Math.max(totalPrep / request.getItems().size(), 10);
        order.setEstimatedReadyAt(Instant.now().plus(averagePrep, ChronoUnit.MINUTES));
        CanteenOrder saved = orderRepository.save(order);
        notificationService.queueNotification(NotificationFactory.orderConfirmation(user, saved));
        return orderMapper.toDto(saved);
    }

    @Transactional
    public OrderDto updateStatus(Long orderId, OrderStatusUpdateRequest request) {
        CanteenOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        order.setStatus(request.getStatus());
        if (request.getStatus() == OrderStatus.READY) {
            notificationService.queueNotification(NotificationFactory.orderReady(order.getUser(), order));
        }
        if (request.getStatus() == OrderStatus.COMPLETED) {
            order.setCompletedAt(Instant.now());
        }
        return orderMapper.toDto(order);
    }

    public List<OrderDto> listOrdersForUser(Long userId) {
        return orderMapper.toDtoList(orderRepository.findByUserIdOrderByCreatedAtDesc(userId));
    }

    public List<OrderDto> listActiveOrders() {
        return orderRepository.findByStatusOrderByCreatedAtAsc(OrderStatus.PREPARING)
                .stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<OrderDto> listAllOrders() {
        return orderMapper.toDtoList(orderRepository.findAll());
    }
}
