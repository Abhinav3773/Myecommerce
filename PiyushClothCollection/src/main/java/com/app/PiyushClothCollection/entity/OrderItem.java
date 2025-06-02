package com.app.PiyushClothCollection.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "orderItems")
public class OrderItem {

    @Id
    private String id;

    @DBRef
    private Order order;

    @DBRef
    private ProductVariant variant;

    private BigDecimal unitPrice;

    private Integer quantity;

    private BigDecimal itemDiscount; // nullable

    private LocalDateTime createdAt;
}
