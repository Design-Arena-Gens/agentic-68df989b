package com.canteen.mapper;

import com.canteen.dto.PaymentMethodDto;
import com.canteen.entity.PaymentMethod;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMethodMapper {
    PaymentMethodDto toDto(PaymentMethod paymentMethod);
}
