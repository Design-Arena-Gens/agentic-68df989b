package com.canteen.mapper;

import com.canteen.dto.NotificationDto;
import com.canteen.entity.Notification;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NotificationMapper {
    NotificationDto toDto(Notification notification);
}
