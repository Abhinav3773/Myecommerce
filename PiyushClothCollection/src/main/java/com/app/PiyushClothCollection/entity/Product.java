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
@Document(collection = "products")
public class Product {

    @Id
    private String id;

    private String name;

    private String description; // optional

    @DBRef
    private Category category;

    @DBRef
    private Subcategory subcategory; // optional

    private BigDecimal basePrice;

    private Integer discountPercent; // nullable

    private Integer taxPercent; // nullable, default 18%

    private Status status;

    private LocalDateTime createdAt;

    public enum Status {
        ACTIVE,
        INACTIVE
    }
}
