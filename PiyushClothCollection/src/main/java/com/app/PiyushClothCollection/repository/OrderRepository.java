package com.app.PiyushClothCollection.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.app.PiyushClothCollection.entity.Order;

public interface OrderRepository extends MongoRepository<Order, String>{
	
	List<Order> findByUserId(String userId);

	Optional<Order> findByOrderId(String orderId);
}
