package com.app.PiyushClothCollection.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.app.PiyushClothCollection.entity.Product;

@Repository
public interface ProductRepository extends MongoRepository<Product, String>{

}
