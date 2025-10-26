package com.canteen.mapper;

import com.canteen.dto.MenuCategoryDto;
import com.canteen.dto.MenuItemDto;
import com.canteen.entity.MenuCategory;
import com.canteen.entity.MenuItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MenuMapper {

    MenuCategoryDto toDto(MenuCategory category);

    @Mapping(target = "category", source = "category")
    MenuItemDto toDto(MenuItem item);
}
