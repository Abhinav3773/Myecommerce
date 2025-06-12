package com.app.PiyushClothCollection.api;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.PiyushClothCollection.dto.CategoryDTO;
import com.app.PiyushClothCollection.entity.Category;
import com.app.PiyushClothCollection.service.CategoryService;

@RestController
@RequestMapping("/category")
public class CategoryAPI {
	
	 @Autowired
    private CategoryService categoryService;

    // Get all categories
    @GetMapping("get-all-category")
    public ResponseEntity<List<CategoryDTO>> getAllCategories() throws IOException{
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    // Get category by categoryId
    @GetMapping("/{categoryId}")
    public ResponseEntity<CategoryDTO> getCategoryByCategoryId(@PathVariable String categoryId) throws IOException{
    	CategoryDTO category = categoryService.getCategoryByCategoryId(categoryId);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    // Add a new category
    @PostMapping("/add-category")
    public ResponseEntity<Category> addCategory(@RequestBody CategoryDTO categoryDTO) throws IOException{
        return ResponseEntity.ok(categoryService.addCategory(categoryDTO));
    }

    // Update a category
    @PutMapping("/{categoryId}")
    public ResponseEntity<Category> updateCategory(@PathVariable String categoryId, @RequestBody CategoryDTO categoryDTO) throws IOException{
        Category updated = categoryService.updateCategory(categoryId, categoryDTO);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // Delete a category
    @DeleteMapping("/{categoryId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable String categoryId) throws IOException{
        boolean deleted = categoryService.deleteCategory(categoryId);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
	
	
}
