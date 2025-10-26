package com.canteen.controller;

import com.canteen.dto.MenuCategoryDto;
import com.canteen.dto.MenuCategoryRequest;
import com.canteen.dto.MenuItemDto;
import com.canteen.dto.MenuItemRequest;
import com.canteen.service.MenuService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/menu")
@PreAuthorize("hasAnyRole('ADMIN','STAFF')")
public class AdminMenuController {

    private final MenuService menuService;

    public AdminMenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @PostMapping("/categories")
    public ResponseEntity<MenuCategoryDto> createCategory(@Valid @RequestBody MenuCategoryRequest request) {
        return ResponseEntity.ok(menuService.createCategory(request));
    }

    @PutMapping("/categories/{id}")
    public ResponseEntity<MenuCategoryDto> updateCategory(@PathVariable Long id,
                                                          @Valid @RequestBody MenuCategoryRequest request) {
        return ResponseEntity.ok(menuService.updateCategory(id, request));
    }

    @PostMapping("/items")
    public ResponseEntity<MenuItemDto> createItem(@Valid @RequestBody MenuItemRequest request) {
        return ResponseEntity.ok(menuService.createItem(request));
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<MenuItemDto> updateItem(@PathVariable Long id,
                                                  @Valid @RequestBody MenuItemRequest request) {
        return ResponseEntity.ok(menuService.updateItem(id, request));
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        menuService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}
