package com.app.PiyushClothCollection.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.app.PiyushClothCollection.entity.Address;

public interface AddressRepository extends MongoRepository<Address, String> {

	List<Address> findByUserId(String userId);
    Optional<Address> findByAddressId(String addressId);
}
