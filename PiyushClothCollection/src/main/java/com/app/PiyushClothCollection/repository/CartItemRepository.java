package com.app.PiyushClothCollection.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.app.PiyushClothCollection.entity.CartItem;

public interface CartItemRepository extends MongoRepository<CartItem, String>{
	List<CartItem> findByUserId(String userId);
    Optional<CartItem> findByUserIdAndProductIdAndVariantId(String userId, String productId, String variantId);
}
