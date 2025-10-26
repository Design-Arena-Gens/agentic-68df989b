package com.canteen.mapper;

import com.canteen.dto.OrderDto;
import com.canteen.dto.OrderItemDto;
import com.canteen.entity.CanteenOrder;
import com.canteen.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {MenuMapper.class, UserMapper.class})
public interface OrderMapper {

    @Mapping(target = "items", source = "items")
    OrderDto toDto(CanteenOrder order);

    OrderItemDto toDto(OrderItem orderItem);

    List<OrderDto> toDtoList(List<CanteenOrder> orders);
}
