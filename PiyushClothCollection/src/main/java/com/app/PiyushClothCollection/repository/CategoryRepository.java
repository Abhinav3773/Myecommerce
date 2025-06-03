package com.app.PiyushClothCollection.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.app.PiyushClothCollection.entity.Category;

@Repository
public interface CategoryRepository extends MongoRepository<Category, String> {
}

