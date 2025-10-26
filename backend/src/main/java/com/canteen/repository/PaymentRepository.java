package com.canteen.repository;

import com.canteen.entity.Payment;
import com.canteen.entity.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByOrderId(Long orderId);

    long countByStatus(PaymentStatus status);

    List<Payment> findByPaidAtBetween(Instant start, Instant end);
}
