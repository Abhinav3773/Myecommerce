package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductVariantDTO {
    private String id;
    private String productId;       // ref to ProductDTO.id
    private String sku;
    private String size;            // nullable (e.g. "M", "L")
    private String color;           // nullable
    private BigDecimal additionalPrice; // default 0
    private Integer stockQty;
    private Integer threshold;
    private String barcode;         // nullable
    private String warehouseId;     // ref to WarehouseDTO.id (nullable)
    private LocalDateTime createdAt;
}