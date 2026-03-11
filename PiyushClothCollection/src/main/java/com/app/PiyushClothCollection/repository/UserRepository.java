package com.app.PiyushClothCollection.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.app.PiyushClothCollection.entity.User;

@Repository
public interface UserRepository extends MongoRepository<User, String>{

	Optional<User> findByPhone(String phone);
    boolean existsByPhone(String phone);

    Optional<User> findByUserId(String userId);
}
