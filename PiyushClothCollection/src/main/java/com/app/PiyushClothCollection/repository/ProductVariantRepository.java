package com.app.PiyushClothCollection.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.app.PiyushClothCollection.entity.ProductVariant;

@Repository
public interface ProductVariantRepository  extends MongoRepository<ProductVariant, String>{

//	List<ProductVariant> findByvariantId(String variantId);
	
	Optional<ProductVariant> findByvariantId(String variantId);
}
