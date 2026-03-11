package com.app.PiyushClothCollection.repository;

import java.util.List;
import java.util.Optional;

import com.app.PiyushClothCollection.entity.Cart;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.app.PiyushClothCollection.entity.CartItem;

public interface CartRepository extends MongoRepository<Cart, String>{
//    Optional<Cart> findByUserId(String userId);
//    Optional<Cart> findByUserIdAndProductIdAndVariantId(String userId, String productId, String variantId);

    Optional<Cart> findByUserId(String userId);
}
