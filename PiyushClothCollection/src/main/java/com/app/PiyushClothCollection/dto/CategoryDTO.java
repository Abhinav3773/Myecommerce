package com.app.PiyushClothCollection.dto;

import com.app.PiyushClothCollection.entity.Category;

public class CategoryDTO {
	
	private String id;
    
    private String categoryId;

    private String categoryName;

    private String description;

    private String createdAt;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	} 
	
	
	
	public static CategoryDTO fromEntity(Category category) {
		CategoryDTO categoryDTO = new CategoryDTO();
		categoryDTO.setCategoryId(category.getCategoryId());
		categoryDTO.setCategoryName(category.getCategoryName());
		categoryDTO.setCreatedAt(category.getCreatedAt());
		categoryDTO.setDescription(category.getDescription());
		categoryDTO.setId(category.getId());
		return categoryDTO;
	}
	
	public static Category toEntity(CategoryDTO categoryDTO) {
		Category category = new Category();
		category.setCategoryId(categoryDTO.getCategoryId());
		category.setCategoryName(categoryDTO.getCategoryName());
		category.setCreatedAt(categoryDTO.getCreatedAt());
		category.setDescription(categoryDTO.getDescription());
		category.setId(categoryDTO.getId());
		return category;
	}
}
