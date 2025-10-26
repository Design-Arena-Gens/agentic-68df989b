package com.canteen.dto;

import com.canteen.entity.enums.DietaryTag;

import java.math.BigDecimal;
import java.util.Set;

public class MenuItemDto {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Boolean available;
    private Set<DietaryTag> dietaryTags;
    private MenuCategoryDto category;
    private String imageUrl;
    private Integer preparationTimeMinutes;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    public Set<DietaryTag> getDietaryTags() {
        return dietaryTags;
    }

    public void setDietaryTags(Set<DietaryTag> dietaryTags) {
        this.dietaryTags = dietaryTags;
    }

    public MenuCategoryDto getCategory() {
        return category;
    }

    public void setCategory(MenuCategoryDto category) {
        this.category = category;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Integer getPreparationTimeMinutes() {
        return preparationTimeMinutes;
    }

    public void setPreparationTimeMinutes(Integer preparationTimeMinutes) {
        this.preparationTimeMinutes = preparationTimeMinutes;
    }
}
