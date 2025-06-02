package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.time.LocalDateTime;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryLogDTO {
    private String id;
    private String variantId;    // ref to ProductVariantDTO.id
    private String warehouseId;  // ref to WarehouseDTO.id (nullable)
    private Integer changeQty;   // positive=in, negative=out
    private String reason;
    private String referenceId;  // e.g. "ORD1001"
    private LocalDateTime createdAt;
}