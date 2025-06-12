package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.PiyushClothCollection.dto.CategoryDTO;
import com.app.PiyushClothCollection.entity.Category;
import com.app.PiyushClothCollection.repository.CategoryRepository;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService{

	@Autowired
    private CategoryRepository categoryRepository;

	@Override
    public List<CategoryDTO> getAllCategories() throws IOException {
		List<Category> categoryList = categoryRepository.findAll();
		List<CategoryDTO> categoryDTOList = new ArrayList<>();
		categoryList.forEach(category -> {
			CategoryDTO categoryDTO = CategoryDTO.fromEntity(category);
			categoryDTOList.add(categoryDTO);
		});
        return categoryDTOList;
    }

    @Override
    public CategoryDTO getCategoryByCategoryId(String categoryId) throws IOException {
    	Category category = categoryRepository.findByCategoryId(categoryId).orElseThrow(() -> new IOException("Category Not Found..."));
    	CategoryDTO categoryDTO = CategoryDTO.fromEntity(category);
    	return categoryDTO;
    }

    @Override
	public Category addCategory(CategoryDTO categoryDTO) throws IOException {
	    // Check if category already exists by categoryId or categoryName
	    boolean exists = categoryRepository.findByCategoryId(categoryDTO.getCategoryId()).isPresent() ||
	                     categoryRepository.findByCategoryNameIgnoreCase(categoryDTO.getCategoryName()).isPresent();
	    if (exists) {
	        throw new IOException("Category Already Exists");
	    }
	    Category category = CategoryDTO.toEntity(categoryDTO);
	    category.setCreatedAt(Instant.now().toString());
	    return categoryRepository.save(category);
	}

    @Override
    public Category updateCategory(String categoryId, CategoryDTO categoryDTO) throws IOException {
        Category existing = categoryRepository.findByCategoryId(categoryId).orElseThrow(() -> new IOException("Category Not Found..."));
       
//        Category existing = existingOpt.get();
        existing.setCategoryName(categoryDTO.getCategoryName());
        existing.setDescription(categoryDTO.getDescription());
        // Optionally update createdAt if needed
        return categoryRepository.save(existing);
    }

    @Override
    public Boolean deleteCategory(String categoryId) throws IOException {
        Optional<Category> existingOpt = categoryRepository.findByCategoryId(categoryId);
        if (existingOpt.isEmpty()) {
            return false;
        }
        categoryRepository.delete(existingOpt.get());
        return true;
    }


}
