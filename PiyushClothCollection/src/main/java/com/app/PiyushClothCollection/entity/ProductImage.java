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
@Document(collection = "productImages")
public class ProductImage {

    @Id
    private String id;

    @DBRef
    private Product product;

    private String url;

    private Boolean isPrimary;

    private LocalDateTime createdAt;
}
