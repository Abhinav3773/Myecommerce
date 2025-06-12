package com.app.PiyushClothCollection.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.app.PiyushClothCollection.entity.Category;

@Repository
public interface CategoryRepository extends MongoRepository<Category, String> {
	Optional<Category> findByCategoryNameIgnoreCase(String categoryName);
	
	Optional<Category> findByCategoryId(String categoryId);

}

