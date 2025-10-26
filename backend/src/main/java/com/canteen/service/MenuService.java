package com.canteen.service;

import com.canteen.dto.MenuCategoryDto;
import com.canteen.dto.MenuCategoryRequest;
import com.canteen.dto.MenuItemDto;
import com.canteen.dto.MenuItemRequest;
import com.canteen.dto.MenuSearchRequest;
import com.canteen.entity.MenuCategory;
import com.canteen.entity.MenuItem;
import com.canteen.mapper.MenuMapper;
import com.canteen.repository.MenuCategoryRepository;
import com.canteen.repository.MenuItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MenuService {

    private final MenuCategoryRepository categoryRepository;
    private final MenuItemRepository itemRepository;
    private final MenuMapper menuMapper;

    public MenuService(MenuCategoryRepository categoryRepository,
                       MenuItemRepository itemRepository,
                       MenuMapper menuMapper) {
        this.categoryRepository = categoryRepository;
        this.itemRepository = itemRepository;
        this.menuMapper = menuMapper;
    }

    public List<MenuCategoryDto> listCategories() {
        return categoryRepository.findAll().stream()
                .map(menuMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public MenuCategoryDto createCategory(MenuCategoryRequest request) {
        MenuCategory category = new MenuCategory();
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setImageUrl(request.getImageUrl());
        return menuMapper.toDto(categoryRepository.save(category));
    }

    @Transactional
    public MenuCategoryDto updateCategory(Long id, MenuCategoryRequest request) {
        MenuCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setImageUrl(request.getImageUrl());
        return menuMapper.toDto(category);
    }

    public List<MenuItemDto> listItems() {
        return itemRepository.findAll().stream()
                .map(menuMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public MenuItemDto createItem(MenuItemRequest request) {
        MenuCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        MenuItem item = new MenuItem();
        applyItemRequest(item, request, category);
        return menuMapper.toDto(itemRepository.save(item));
    }

    @Transactional
    public MenuItemDto updateItem(Long id, MenuItemRequest request) {
        MenuItem item = itemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Menu item not found"));
        MenuCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        applyItemRequest(item, request, category);
        return menuMapper.toDto(item);
    }

    @Transactional
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }

    public List<MenuItemDto> search(MenuSearchRequest request) {
        MenuSearchRequest effectiveRequest = request != null ? request : new MenuSearchRequest();
        List<MenuItem> items;
        if (effectiveRequest.getCategoryId() != null) {
            items = itemRepository.findByCategoryId(effectiveRequest.getCategoryId());
        } else if (StringUtils.hasText(effectiveRequest.getKeyword())) {
            items = itemRepository.searchByKeyword(effectiveRequest.getKeyword());
        } else {
            items = itemRepository.findAll();
        }
        if (effectiveRequest.getDietaryTags() != null && !effectiveRequest.getDietaryTags().isEmpty()) {
            Set<MenuItem> filtered = items.stream()
                    .filter(item -> item.getDietaryTags().containsAll(effectiveRequest.getDietaryTags()))
                    .collect(Collectors.toSet());
            items = filtered.stream().toList();
        }
        return items.stream().map(menuMapper::toDto).collect(Collectors.toList());
    }

    private void applyItemRequest(MenuItem item, MenuItemRequest request, MenuCategory category) {
        item.setName(request.getName());
        item.setDescription(request.getDescription());
        item.setPrice(request.getPrice());
        item.setAvailable(request.getAvailable() != null ? request.getAvailable() : Boolean.TRUE);
        item.setDietaryTags(request.getDietaryTags());
        item.setCategory(category);
        item.setImageUrl(request.getImageUrl());
        item.setPreparationTimeMinutes(request.getPreparationTimeMinutes());
    }
}
