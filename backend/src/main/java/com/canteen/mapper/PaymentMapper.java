package com.canteen.mapper;

import com.canteen.dto.PaymentResponse;
import com.canteen.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "paymentId", source = "id")
    PaymentResponse toDto(Payment payment);
}
