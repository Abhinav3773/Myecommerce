package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {
    private String id;
    private String name;
    private String description;     // nullable
    private String categoryId;      // ref to CategoryDTO.id
    private String subcategoryId;   // ref to SubcategoryDTO.id (nullable)
    private BigDecimal basePrice;
    private Integer discountPercent; // nullable
    private Integer taxPercent;      // nullable (e.g. 18)
    private Status status;
    private LocalDateTime createdAt;

    public enum Status {
        ACTIVE,
        INACTIVE
    }
}
