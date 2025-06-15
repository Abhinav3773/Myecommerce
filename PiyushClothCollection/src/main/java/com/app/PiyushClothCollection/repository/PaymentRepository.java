package com.app.PiyushClothCollection.repository;

import com.app.PiyushClothCollection.entity.Coupon;
import com.app.PiyushClothCollection.entity.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends MongoRepository<Payment, String> {

    Optional<Payment> findByPaymentId(String paymentId);
    List<Payment> findByUserId(String userId);
    List<Payment> findByOrderId(String orderId);
    List<Payment> findByTransactionId(String transactionId);
    List<Payment> findByStatus(String status);

    // Flexible search using MongoDB query
    @Query("{ $and: [ "
            + "{ $or: [ { 'userId': ?0 }, { ?0: null } ] },"
            + "{ $or: [ { 'orderId': ?1 }, { ?1: null } ] },"
            + "{ $or: [ { 'status': ?2 }, { ?2: null } ] },"
            + "{ $or: [ { 'transactionId': ?3 }, { ?3: null } ] }"
            + "] }")
    List<Payment> search(String userId, String orderId, String status, String transactionId);
}
