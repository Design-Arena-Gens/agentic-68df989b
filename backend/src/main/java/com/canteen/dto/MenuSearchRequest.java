package com.canteen.dto;

import com.canteen.entity.enums.DietaryTag;

import java.util.Set;

public class MenuSearchRequest {

    private String keyword;
    private Long categoryId;
    private Set<DietaryTag> dietaryTags;

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Set<DietaryTag> getDietaryTags() {
        return dietaryTags;
    }

    public void setDietaryTags(Set<DietaryTag> dietaryTags) {
        this.dietaryTags = dietaryTags;
    }
}
