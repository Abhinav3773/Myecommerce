package com.app.PiyushClothCollection.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.app.PiyushClothCollection.entity.Product;
import com.app.PiyushClothCollection.entity.ProductVariant;

@Repository
public interface ProductRepository extends MongoRepository<Product, String>{


	List<Product> findByCategoryNameIgnoreCase(String categoryName);

	Optional<Product> findByProductId(String productId);

	//	@Query("{ 'productVariants.variantId': ?0 }")
//    Product findByVariantId(String variantId);

	@Aggregation(pipeline = {
			"{ $match: { productId: ?0 } }",
			"{ $unwind: '$productVariants' }",
			"{ $match: { 'productVariants.variantId': ?1 } }",
			"{ $replaceRoot: { newRoot: '$productVariants' } }",
			"{ $limit: 1 }"
	})
	    ProductVariant findVariantByVariantId(String productId, String variantId);

}
