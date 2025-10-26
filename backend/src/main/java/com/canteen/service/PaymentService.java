package com.canteen.service;

import com.canteen.dto.PaymentRequest;
import com.canteen.dto.PaymentResponse;
import com.canteen.entity.CanteenOrder;
import com.canteen.entity.Payment;
import com.canteen.entity.enums.PaymentStatus;
import com.canteen.mapper.PaymentMapper;
import com.canteen.repository.CanteenOrderRepository;
import com.canteen.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final CanteenOrderRepository orderRepository;
    private final PaymentMapper paymentMapper;
    private final PaymentGatewayService paymentGatewayService;

    public PaymentService(PaymentRepository paymentRepository,
                          CanteenOrderRepository orderRepository,
                          PaymentMapper paymentMapper,
                          PaymentGatewayService paymentGatewayService) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
        this.paymentMapper = paymentMapper;
        this.paymentGatewayService = paymentGatewayService;
    }

    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {
        CanteenOrder order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        String transactionId = paymentGatewayService.createPaymentIntent(order.getTotalAmount(), "usd", order.getUser().getEmail());
        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setAmount(order.getTotalAmount());
        payment.setProvider(request.getProvider());
        payment.setProviderTransactionId(transactionId);
        payment.setStatus(PaymentStatus.SUCCEEDED);
        payment.setPaidAt(Instant.now());
        order.setPaymentStatus(PaymentStatus.SUCCEEDED);
        orderRepository.save(order);
        return paymentMapper.toDto(paymentRepository.save(payment));
    }
}
