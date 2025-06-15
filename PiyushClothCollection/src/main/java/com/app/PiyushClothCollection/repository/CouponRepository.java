package com.app.PiyushClothCollection.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.app.PiyushClothCollection.entity.Coupon;

@Repository
public interface CouponRepository  extends MongoRepository<Coupon, String>{

	Optional<Coupon> findByCouponId(String couponId);
	List<Coupon> findByCodeContainingIgnoreCase(String code);
	Optional<Coupon> findByCode(String code);
}
