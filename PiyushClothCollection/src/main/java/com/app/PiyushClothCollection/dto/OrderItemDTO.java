package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemDTO {
    private String id;
    private String orderId;         // ref to OrderDTO.id
    private String variantId;       // ref to ProductVariantDTO.id
    private BigDecimal unitPrice;
    private Integer quantity;
    private BigDecimal itemDiscount; // nullable
    private LocalDateTime createdAt;
}