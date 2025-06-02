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
@Document(collection = "productVariants")
public class ProductVariant {

    @Id
    private String id;

    @DBRef
    private Product product;

    private String sku;

    private String size;  // e.g. “S”, “M”, “L” (nullable)

    private String color; // nullable

    private BigDecimal additionalPrice; // can be 0

    private Integer stockQty;

    private Integer threshold; // when stock ≤ threshold, show low-stock

    private String barcode; // nullable

    @DBRef
    private Warehouse warehouse; // which warehouse holds this SKU

    private LocalDateTime createdAt;
}