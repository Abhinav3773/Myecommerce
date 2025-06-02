package com.app.PiyushClothCollection.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.LocalDateTime;

/**
 * Represents a coupon applied to a specific order.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "orderCoupons")
public class OrderCoupon {

    @Id
    private String id;

    @DBRef
    private Order order;

    @DBRef
    private Coupon coupon;

    private LocalDateTime createdAt;
}
