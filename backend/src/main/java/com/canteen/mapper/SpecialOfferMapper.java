package com.canteen.mapper;

import com.canteen.dto.SpecialOfferDto;
import com.canteen.entity.SpecialOffer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SpecialOfferMapper {
    SpecialOfferDto toDto(SpecialOffer offer);
}
