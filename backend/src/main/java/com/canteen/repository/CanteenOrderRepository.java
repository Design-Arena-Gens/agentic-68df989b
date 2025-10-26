package com.canteen.repository;

import com.canteen.entity.CanteenOrder;
import com.canteen.entity.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface CanteenOrderRepository extends JpaRepository<CanteenOrder, Long> {
    List<CanteenOrder> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<CanteenOrder> findByStatusOrderByCreatedAtAsc(OrderStatus status);

    long countByStatus(OrderStatus status);

    List<CanteenOrder> findByCreatedAtBetween(Instant start, Instant end);
}
