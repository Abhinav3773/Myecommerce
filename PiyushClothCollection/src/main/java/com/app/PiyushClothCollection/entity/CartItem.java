package com.app.PiyushClothCollection.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "cartItems")
public class CartItem {

    @Id
    private String id;

    @DBRef
    private User user;

    @DBRef
    private ProductVariant variant;

    private Integer quantity;

    private LocalDateTime addedAt;
}
