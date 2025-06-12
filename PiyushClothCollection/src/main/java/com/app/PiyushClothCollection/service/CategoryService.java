package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;

import com.app.PiyushClothCollection.dto.CategoryDTO;
import com.app.PiyushClothCollection.entity.Category;

public interface CategoryService {

	public List<CategoryDTO> getAllCategories() throws IOException;
	
	public CategoryDTO getCategoryByCategoryId(String categoryId) throws IOException;
	
	public Category addCategory(CategoryDTO categoryDTO) throws IOException;
	
	public Category updateCategory(String categoryId, CategoryDTO categoryDTO) throws IOException;
	
	public Boolean deleteCategory(String categoryId) throws IOException;
}
