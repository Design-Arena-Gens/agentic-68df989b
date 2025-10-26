package com.canteen.controller;

import com.canteen.dto.MenuItemDto;
import com.canteen.dto.MenuSearchRequest;
import com.canteen.service.MenuService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/public/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/categories")
    public ResponseEntity<?> categories() {
        return ResponseEntity.ok(menuService.listCategories());
    }

    @GetMapping("/items")
    public ResponseEntity<List<MenuItemDto>> items() {
        return ResponseEntity.ok(menuService.listItems());
    }

    @PostMapping("/search")
    public ResponseEntity<List<MenuItemDto>> search(@RequestBody(required = false) MenuSearchRequest request) {
        return ResponseEntity.ok(menuService.search(request));
    }
}
