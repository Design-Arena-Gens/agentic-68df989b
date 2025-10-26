package com.canteen.service.analytics;

import com.canteen.dto.AnalyticsSummaryDto;
import com.canteen.entity.CanteenOrder;
import com.canteen.entity.OrderItem;
import com.canteen.entity.enums.OrderStatus;
import com.canteen.repository.CanteenOrderRepository;
import com.canteen.repository.PaymentRepository;
import com.canteen.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private final CanteenOrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    public AnalyticsService(CanteenOrderRepository orderRepository,
                            PaymentRepository paymentRepository,
                            UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
    }

    public AnalyticsSummaryDto generateSummary(Instant start, Instant end) {
        List<CanteenOrder> orders = orderRepository.findByCreatedAtBetween(start, end);
        BigDecimal totalSales = orders.stream()
                .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
                .map(CanteenOrder::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long totalOrders = orders.size();
        long activeUsers = userRepository.count();

        Map<String, Long> topItemAggregation = new HashMap<>();
        for (CanteenOrder order : orders) {
            for (OrderItem item : order.getItems()) {
                topItemAggregation.merge(item.getMenuItem().getName(), item.getQuantity().longValue(), Long::sum);
            }
        }

        Map<String, BigDecimal> salesByDay = new HashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd").withZone(ZoneId.systemDefault());
        for (CanteenOrder order : orders) {
            String key = formatter.format(order.getCreatedAt());
            salesByDay.merge(key, order.getTotalAmount(), BigDecimal::add);
        }

        AnalyticsSummaryDto summary = new AnalyticsSummaryDto();
        summary.setTotalSales(totalSales);
        summary.setTotalOrders(totalOrders);
        summary.setActiveUsers(activeUsers);
        summary.setTopItems(topItemAggregation.entrySet().stream()
                .map(entry -> {
                    AnalyticsSummaryDto.TopItem topItem = new AnalyticsSummaryDto.TopItem();
                    topItem.setItemName(entry.getKey());
                    topItem.setQuantitySold(entry.getValue());
                    return topItem;
                }).sorted((a, b) -> Long.compare(b.getQuantitySold(), a.getQuantitySold()))
                .limit(5)
                .collect(Collectors.toList()));
        summary.setSalesByDay(salesByDay.entrySet().stream()
                .map(entry -> {
                    AnalyticsSummaryDto.SalesByPeriod sales = new AnalyticsSummaryDto.SalesByPeriod();
                    sales.setLabel(entry.getKey());
                    sales.setTotal(entry.getValue());
                    return sales;
                })
                .collect(Collectors.toList()));
        return summary;
    }
}
